package ch.fhnw.ds.snapshot.chandylamport;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ActorSystem;
import org.apache.pekko.actor.Props;
import org.apache.pekko.pattern.Patterns;
import org.apache.pekko.util.Timeout;

import scala.concurrent.Await;
import scala.concurrent.Future;
import scala.concurrent.duration.Duration;

public class Bank {

    record Transfer(ActorRef to, int amount) {}
    record Init(List<ActorRef> peers) {} // initialization of neighbor list

    // Chandy-Lamport snapshot messages
    record InitSnapshot(int snapshotId) {}
    record Marker(int snapshotId) {}
    record GetSnapshot(int snapshotId) {}
    record SnapshotResult(int snapshotId, String actor, int balance,
                          Map<ActorRef, List<Integer>> channels) {}

    private static final AtomicInteger snapshotCounter = new AtomicInteger(0);

    public static void main(String[] args) throws Exception {
        ActorSystem as = ActorSystem.create();

        List<Integer> values = List.of(108, 76, 12, 60, 36);
        int totalMoney = values.stream().mapToInt(x -> x).sum();
        System.out.println("Total money in the system: " + totalMoney);  // 292

        List<ActorRef> actors = IntStream.range(0, values.size())
                .mapToObj(n -> as.actorOf(Props.create(AccountActor.class, values.get(n)), "Account-" + n))
                .toList();

        // Give every actor the full peer list so it can reach all channels.
        actors.forEach(a -> a.tell(new Init(actors), ActorRef.noSender()));

        var r = new Random();

        // Background thread: take a Chandy-Lamport snapshot every 500 ms.
        Thread snapshotThread = new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(500);
                    takeSnapshot(actors, snapshotCounter.incrementAndGet(), totalMoney);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        snapshotThread.setDaemon(true);
        snapshotThread.start();

        // Main loop: keep sending random transfers to keep the system busy.
        while (true) {
            Thread.sleep(22);
            int id1 = r.nextInt(actors.size());
            int id2 = r.nextInt(actors.size());
            actors.get(id1).tell(new Transfer(actors.get(id2), r.nextInt(100)), null);
        }
    }

    private static void takeSnapshot(List<ActorRef> actors, int snapshotId,
                                     int expectedTotal) throws Exception {
        // Step 1: trigger the snapshot at an arbitrary actor
        var initiatorId = new Random().nextInt(actors.size());
        actors.get(initiatorId).tell(new InitSnapshot(snapshotId), ActorRef.noSender());
//        initiatorId = new Random().nextInt(actors.size());
//        actors.get(initiatorId).tell(new InitSnapshot(snapshotId), ActorRef.noSender());

        // Step 2: ask every actor for its result.
        Timeout timeout = new Timeout(5, TimeUnit.SECONDS);
        List<Future<Object>> futures = actors.stream()
                .map(a -> Patterns.ask(a, new GetSnapshot(snapshotId), timeout))
                .toList();

        // Step 3: reconstruct global state = process states + channel states.
        int processSum = 0;
        int channelSum = 0;
        System.out.println("--- Snapshot #" + snapshotId + " ---");
        for (var f : futures) {
            var res = (SnapshotResult) Await.result(f, Duration.Inf());
            int nOfMessages = res.channels().values().stream().mapToInt(l -> l.size()).sum();
            int inFlight = res.channels().values().stream()
                    .flatMap(List::stream).mapToInt(Integer::intValue).sum();
            processSum += res.balance();
            channelSum += inFlight;
            System.out.printf("  %-12s  balance=%5d  in-flight=%5d [%d messages]%n",
                    res.actor(), res.balance(), inFlight, nOfMessages);
        }
        int total = processSum + channelSum;
        System.out.printf("  TOTAL            process=%d + channels=%d = %d  %s%n%n",
                processSum, channelSum, total,
                total == expectedTotal ? "OK" : "WRONG (expected " + expectedTotal + ")");
    }
}
