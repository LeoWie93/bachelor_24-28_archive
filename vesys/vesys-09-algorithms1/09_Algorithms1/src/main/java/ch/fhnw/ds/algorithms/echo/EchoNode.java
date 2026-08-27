package ch.fhnw.ds.algorithms.echo;

import java.util.HashSet;
import java.util.Set;

import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.ActorRef;
import ch.fhnw.ds.algorithms.echo.EchoTest.Start;
import ch.fhnw.ds.algorithms.echo.EchoTest.Token;

public class EchoNode extends AbstractActor {
    private final Set<ActorRef> neighbours = new HashSet<>();
    private ActorRef parent;
    private int counter = 0; // number of received tokens

    @Override
    public Receive createReceive() {
        return receiveBuilder().matchAny(t -> onReceive(t)).build();
    }

    private void onReceive(Object msg) {
        switch (msg) {
        case ActorRef actor -> {
            neighbours.add(actor);
        }
        case Start value -> {
            parent = getSender();
            neighbours.forEach(a -> a.tell(new Token(), getSelf()));
        }
        case Token token -> {
            counter++;
            if (parent == null) {
                parent = getSender();
                System.out.printf("Actor %s got informed by %s%n", getSelf(), getSender());
                neighbours.stream().filter(a -> a != parent).forEach(a -> a.tell(token, getSelf()));
            }
            if (counter == neighbours.size()) {
                parent.tell(token, getSelf());
            }
        }
        default -> {
            System.out.printf("%s unhandled message received: %s%n", getSelf(), msg);
            unhandled(msg);
        }
        }
    }

}