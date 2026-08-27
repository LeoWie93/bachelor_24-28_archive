package ch.fhnw.ds.algorithms.election;

import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ActorSystem;
import org.apache.pekko.actor.Props;
import org.apache.pekko.dispatch.Futures;
import org.apache.pekko.pattern.Patterns;
import org.apache.pekko.util.Timeout;
import scala.concurrent.Await;
import scala.concurrent.Future;
import scala.concurrent.duration.Duration;

public class ElectionTest {

    static record Start() { }
    static record Token(int value) { }
    static record Reset(int value) { }

    static final int N = 1000; // size of the ring, i.e. number of nodes
    static final int K = 10;   // number of nodes starting an election

    public static void main(String[] args) throws Exception {
        ActorSystem as = ActorSystem.create();
        Random r = new Random();
        Timeout timeout = new Timeout(5, TimeUnit.SECONDS);

        List<ActorRef> actors = IntStream.range(0, N)
                .mapToObj(n -> as.actorOf(Props.create(ElectionNode.class, n), "Node" + n))
                .toList();
        for (int i = 0; i < actors.size(); i++) actors.get(i).tell(actors.get((i + 1) % N), null);

        List<Future<Object>> list = IntStream.range(0, K)
                .mapToObj(n -> Patterns.ask(actors.get(r.nextInt(N)), new Start(), timeout))
                .toList();

        Future<Object> res = Futures.firstCompletedOf(list, as.dispatcher());
        String result = (String) Await.result(res, Duration.Inf());
        System.out.println(result);

        as.terminate();
    }

}
