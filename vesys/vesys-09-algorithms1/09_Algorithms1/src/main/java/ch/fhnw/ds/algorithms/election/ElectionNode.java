package ch.fhnw.ds.algorithms.election;

import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.ActorRef;
import ch.fhnw.ds.algorithms.election.ElectionTest.Reset;
import ch.fhnw.ds.algorithms.election.ElectionTest.Start;
import ch.fhnw.ds.algorithms.election.ElectionTest.Token;

public class ElectionNode extends AbstractActor {
    private final int id; // id of this actor

    private ActorRef next; // ring references
    private ActorRef initiator; // initiator of the election
    private ActorRef masterRef; // reference to the master node
    private int master = Integer.MIN_VALUE; // id of the elected node

    public ElectionNode(int id) {
        this.id = id;
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder().matchAny(t -> onReceive(t)).build();
    }

    private void onReceive(Object msg) {
        switch (msg) {
        case ActorRef actor -> {
            next = actor;
        }
        case Start start -> {
            if (master >= 0) {
                System.out.println("start is no longer possible " + getSelf());
            } else {
                initiator = getSender();
                master = id;
                next.tell(new Token(master), getSelf());
            }
        }
        case Token token -> {
            if (token.value() > master) {
                master = token.value();
                next.tell(token, getSelf());
            } else if (token.value() == id) {
                System.out.println("hurray, I got elected " + getSelf());
                next.tell(new Reset(id), getSelf());
            } else {
                System.out.println("I lost the election: " + getSelf());
            }
        }
        case Reset reset -> {
            master = Integer.MIN_VALUE;
            masterRef = getSender();
            if (reset.value() == id) {
                initiator.tell("its me " + id, getSelf());
            } else {
                next.forward(reset, getContext());
            }
        }
        default -> {
            System.out.println("UnHandled Message Received");
            unhandled(msg);
        }
        }
    }

}