package ch.fhnw.ds.snapshot.chandylamport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.pekko.actor.AbstractActorWithStash;
import org.apache.pekko.actor.ActorRef;

import ch.fhnw.ds.snapshot.chandylamport.Bank.GetSnapshot;
import ch.fhnw.ds.snapshot.chandylamport.Bank.Init;
import ch.fhnw.ds.snapshot.chandylamport.Bank.InitSnapshot;
import ch.fhnw.ds.snapshot.chandylamport.Bank.Marker;
import ch.fhnw.ds.snapshot.chandylamport.Bank.SnapshotResult;
import ch.fhnw.ds.snapshot.chandylamport.Bank.Transfer;

public class AccountActor extends AbstractActorWithStash {
    private int balance;

    /** All other actors – populated once via {@link Init}. */
    private List<ActorRef> peers = List.of();

    /** ID of the in-progress snapshot; -1 when no snapshot is active. */
    private int activeSnapshotId = -1;

    /** The balance recorded at the instant this actor saved its local state. */
    private int snapshotBalance;

    /**
     * Channels still being recorded.  When this set becomes empty this actor's
     * local snapshot is complete.
     */
    private Set<ActorRef> awaitingMarkerFrom = new HashSet<>();

    /**
     * For each open channel: the list of credit ({@link Integer}) messages that
     * arrived after this actor saved its state and before the Marker on that
     * channel arrived.  These are the "in-transit" amounts that make up the
     * channel state of the consistent cut.
     */
    private Map<ActorRef, List<Integer>> channelMessages = new HashMap<>();

    public AccountActor(int balance) {
        if (balance < 0) throw new IllegalArgumentException();
        this.balance = balance;
        System.out.printf("%s Initial Balance: %d%n", getSelf().path().name(), balance);
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder().matchAny(t -> onReceive(t)).build();
    }

    private void onReceive(Object msg) {
        switch (msg) {
        case Init(var p) ->
            // Filter out self: an actor has no channel to itself.
            peers = p.stream().filter(a -> !a.equals(getSelf())).toList();

        case Transfer(var to, var amount) -> {
            if(getSelf().equals(to)) return;
            balance -= amount;
            to.tell(amount, getSelf());
        }

        case Integer amount -> {
            balance += amount;

            // If this channel is still open (Marker not yet received from
            // getSender()), this credit is part of the channel state: it left
            // the sender after the sender saved its state (the Marker came
            // after it) but arrived here before the Marker reached us.
            if (activeSnapshotId >= 0 && awaitingMarkerFrom.contains(getSender())) {
                channelMessages.get(getSender()).add(amount);
            }
        }

        case InitSnapshot(var id) -> {
            if(activeSnapshotId == id) return;
            if(activeSnapshotId != -1) throw new IllegalStateException();
            activeSnapshotId = id;

            // 1. Save local state.
            snapshotBalance = balance;

            // 2. Start recording ALL incoming channels.
            awaitingMarkerFrom = new HashSet<>(peers);
            channelMessages    = new HashMap<>();
            peers.forEach(p -> channelMessages.put(p, new ArrayList<>()));

            // 3. Send Marker on every outgoing channel to signal peers.
            // peers.forEach(p -> p.tell(new Marker(id), getSelf()));
            for(var p : peers) {
                sleep(50); // provokes in-flight values
                p.tell(new Marker(id), getSelf());
            }

            // Edge case: no peers => snapshot is immediately complete.
            checkComplete(id);
        }

        case Marker(var id) -> {
            var from = getSender();

            if (activeSnapshotId != id) {
                // First Marker received for this snapshot round.
                activeSnapshotId = id;

                // 1. Save local state.
                snapshotBalance = balance;

                // 2. The channel from 'from' is immediately CLOSED with an
                //    EMPTY state.  Because channels are FIFO, the Marker is the
                //    last message 'from' sent before saving its own state; any
                //    message 'from' sent after its state-save will carry a
                //    Marker ahead of it.  Nothing can be in transit on that
                //    channel at this cut point.
                awaitingMarkerFrom = new HashSet<>(peers);
                awaitingMarkerFrom.remove(from);   // channel from 'from' = []

                channelMessages = new HashMap<>();
                awaitingMarkerFrom.forEach(p -> channelMessages.put(p, new ArrayList<>()));

                // 3. Forward Marker on all outgoing channels so every other
                //    actor learns it must save its state too.
                peers.forEach(p -> p.tell(new Marker(id), getSelf()));

            } else {
                // -------------------------------------------------------------
                // SUBSEQUENT Marker on an already-open channel: close it.
                // All credits from 'from' that arrived after our state-save and
                // before this Marker are already collected in channelMessages.
                // -------------------------------------------------------------
                awaitingMarkerFrom.remove(from);
            }

            checkComplete(id);
        }

        case GetSnapshot(var id) -> {
            if (activeSnapshotId == id && awaitingMarkerFrom.isEmpty()) {
                getSender().tell(buildResult(id), getSelf());
                activeSnapshotId = -1;
            } else {
                stash();
            }
        }

        default -> unhandled(msg);
        }
    }

    /**
     * Called after every state-change that could complete the local snapshot. When
     * all channels are closed, unstash pending {@link GetSnapshot} messages (if
     * any).
     */
    private void checkComplete(int id) {
        if (awaitingMarkerFrom.isEmpty()) {
            unstashAll();
        }
    }

    private SnapshotResult buildResult(int id) {
        Map<ActorRef, List<Integer>> copy = new HashMap<>();
        channelMessages.forEach((k, v) -> copy.put(k, List.copyOf(v)));
        return new SnapshotResult(id, getSelf().path().name(), snapshotBalance, copy);
    }
    
    private static void sleep(long millis) {
        try { Thread.sleep(millis); } catch (InterruptedException e) {  }
    }
}