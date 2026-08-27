package ch.fhnw.ds.snapshot;

import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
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
    record GetValue() {}

    public static void main(String[] args) throws Exception {
        ActorSystem as = ActorSystem.create();

        List<Integer> values = List.of(108, 76, 12, 60, 36);
        List<ActorRef> actors = IntStream.range(0, values.size())
                .mapToObj(n -> as.actorOf(Props.create(AccountActor.class, values.get(n)), "Account-" + n))
                .toList();
        int expectedSum = values.stream().mapToInt(x -> x).sum();
        System.out.println(expectedSum);

        var r = new Random();
        Thread snapshotThread = new Thread(() -> {
            try {
                countSum(actors, expectedSum);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        snapshotThread.setDaemon(true);
        snapshotThread.start();

        while(true) {
            Thread.sleep(22);
            var id1 = r.nextInt(values.size());
            var id2 = r.nextInt(values.size());
            actors.get(id1).tell(new Transfer(actors.get(id2), r.nextInt(100)), null);
        }
    }

    private static void countSum(List<ActorRef> actors, int expectedSum) throws Exception {
        while(true) {
            Timeout timeout = new Timeout(5, TimeUnit.SECONDS);
            List<Future<Object>> list = actors.stream().map(a -> Patterns.ask(a, new GetValue(), timeout)).toList();

            int sum = list.stream()
                    .mapToInt(f -> {
                        try {
                            return (Integer) Await.result(f, Duration.Inf());
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .sum();
            if(sum != expectedSum) System.out.println("computed sum: " + sum);
            Thread.sleep(77);
        }
    }

}
