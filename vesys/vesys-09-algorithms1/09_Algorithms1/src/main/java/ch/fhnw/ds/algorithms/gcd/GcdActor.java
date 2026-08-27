package ch.fhnw.ds.algorithms.gcd;

import java.util.HashSet;
import java.util.Set;

import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.ActorRef;

public class GcdActor extends AbstractActor {
    private int n;
    private final Set<ActorRef> neighbours = new HashSet<>();

    public GcdActor(int n) {
        if (n <= 0) throw new IllegalArgumentException();
        this.n = n;
        System.out.printf("%s Initial Value: %d%n", getSelf(), n);
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder().matchAny(t -> onReceive(t)).build();
    }

    private void onReceive(Object msg) {
        switch (msg) {
        case ActorRef actor -> {
            neighbours.add(actor);
            if (neighbours.size() == 2) {
                neighbours.forEach(a -> a.tell(n, getSelf()));
            }
        }
        case Integer value -> {
            System.out.printf("%s received value %d from %s%n", getSelf(), value, getSender());
            if (value < n) {
                n = ((n - 1) % value) + 1;
                System.out.printf("%s current value: %d%n", getSelf(), n);
                neighbours.forEach(a -> a.tell(n, getSelf()));
            }
        }
        default -> {
            System.out.println("UnHandled Message Received");
            unhandled(msg);
        }
        }
    }

    @SuppressWarnings("unused")
    private void tell(ActorRef to, Object msg, ActorRef from) {
        System.out.printf("%s => %s [%s]%n", from, to, msg);
        to.tell(msg, from);
    }

}