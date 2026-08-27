package ch.fhnw.ds.algorithms.gcd;

import java.util.List;
import java.util.stream.IntStream;

import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ActorSystem;
import org.apache.pekko.actor.Props;

public class GcdTest {

    public static void main(String[] args) throws Exception {
        ActorSystem as = ActorSystem.create();

        List<Integer> values = List.of(108, 76, 12, 60, 36);
        List<ActorRef> actors = IntStream.range(0, values.size())
                .mapToObj(n -> as.actorOf(Props.create(GcdActor.class, values.get(n)), "GCD" + n))
                .toList();

        final int size = actors.size();
        for (int i = 0; i < size; i++) {
            actors.get(i).tell(actors.get((i + 1) % size), null);
            actors.get(i).tell(actors.get((i - 1 + size) % size), null);
        }
    }

}
