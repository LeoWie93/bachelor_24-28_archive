package ch.fhnw.ds.algorithms.echo;

import java.util.List;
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

public class EchoTest {

    static record Start() { }
    static record Token() { }

    public static void main(String[] args) throws Exception {
        ActorSystem as = ActorSystem.create();

        List<ActorRef> actors = IntStream.range(0, 8)
                .mapToObj(n -> as.actorOf(Props.create(EchoNode.class), "Node" + n))
                .toList();

        addEdge(actors, 0, 1);
        addEdge(actors, 0, 7);
        addEdge(actors, 1, 2);
        addEdge(actors, 1, 3);
        addEdge(actors, 2, 4);
        addEdge(actors, 3, 4);
        addEdge(actors, 4, 5);
        addEdge(actors, 5, 6);
        addEdge(actors, 7, 5);

        Timeout timeout = new Timeout(5, TimeUnit.SECONDS);
        Future<Object> res = Patterns.ask(actors.get(0), new Start(), timeout);
        Object result = Await.result(res, Duration.Inf());
        System.out.println(result);

        as.terminate();
    }

    static void addEdge(List<ActorRef> actors, int from, int to) {
        actors.get(from).tell(actors.get(to), null);
        actors.get(to).tell(actors.get(from), null);
    }

}
