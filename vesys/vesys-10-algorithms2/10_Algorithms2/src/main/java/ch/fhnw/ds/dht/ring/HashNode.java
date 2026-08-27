package ch.fhnw.ds.dht.ring;

import java.util.HashMap;
import java.util.Map;

import org.apache.pekko.actor.AbstractActorWithStash;
import org.apache.pekko.actor.ActorRef;
import ch.fhnw.ds.dht.ring.HashTest.AddNode;
import ch.fhnw.ds.dht.ring.HashTest.Get;
import ch.fhnw.ds.dht.ring.HashTest.Get2;
import ch.fhnw.ds.dht.ring.HashTest.Partition;
import ch.fhnw.ds.dht.ring.HashTest.PartitionAnswer;
import ch.fhnw.ds.dht.ring.HashTest.Print;
import ch.fhnw.ds.dht.ring.HashTest.Put;
import ch.fhnw.ds.dht.ring.HashTest.Put2;
import ch.fhnw.ds.dht.ring.HashTest.Result;
import ch.fhnw.ds.dht.ring.HashTest.SetNext;

public class HashNode extends AbstractActorWithStash {
    private final int id;
    private ActorRef next;
    private int nextId; // id of next node in the ring, used when adding a new node

    private boolean dataReceived = false; // indicates whether the node has received its data with a PartitionAnswer message

    private final Map<Object, Object> values = new HashMap<>();

    public HashNode(int id) {
        this.id = id;
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder().matchAny(t -> initialBehavior(t)).build();
    }

    private void initialBehavior(Object msg) {
        switch (msg) {
        case SetNext setNext -> {
            next = setNext.next();
            nextId = setNext.nextId();
            unstashAll();
            getContext().become(receiveBuilder().matchAny(t -> normalBehavior(t)).build());
        }
        default -> {
            // stash all messages as long as the next reference is not set
            stash();
        }
        }
    }

    private void normalBehavior(Object msg) {
        switch (msg) {
        case Put put -> {
            next.tell(new Put2(put.key(), put.value(), this.id), getSelf());
        }
        case Put2 put2 -> {
            int hash = put2.key().hashCode();
            if (between(hash, put2.previousId(), this.id)) {
                if (dataReceived) {
                    values.put(put2.key(), put2.value());
                } else {
                    stash();
                }
            } else {
                next.tell(new Put2(put2.key(), put2.value(), this.id), getSelf());
            }
        }
        case Get get -> {
            next.tell(new Get2(get.key(), this.id, 1), getSender());
        }
        case Get2 get2 -> {
            int hash = get2.key().hashCode();
            if (between(hash, get2.previousId(), this.id)) {
                if (dataReceived) {
                    getSender().tell(new Result(this.id, values.get(get2.key()), get2.counter()), getSelf());
                } else {
                    stash();
                }
            } else {
                next.tell(new Get2(get2.key(), this.id, get2.counter() + 1), getSender());
            }
        }
        case AddNode add -> {
            if (between(add.newId(), this.id, this.nextId)) {
                next.tell(new Partition(add.newId()), add.newActor());
                add.newActor().tell(new SetNext(this.nextId, this.next), getSelf());
                this.next = add.newActor();
                this.nextId = add.newId();
            } else {
                next.tell(new AddNode(add.newId(), add.newActor()), getSelf());
            }
        }
        case Partition partition -> {
            if (dataReceived) {
                Map<Object, Object> res = new HashMap<>();
                var it = values.entrySet().iterator();
                while (it.hasNext()) {
                    var entry = it.next();
                    var hash = entry.getKey().hashCode();
                    if (!between(hash, partition.id(), this.id)) {
                        res.put(entry.getKey(), entry.getValue());
                        it.remove();
                    }
                }
                getSender().tell(new PartitionAnswer(res), getSelf());
            } else {
                stash();
            }
        }
        case PartitionAnswer partitionAnswer -> {
            System.out.printf("moved %d values to node %d%n", partitionAnswer.map().size(), this.id);
            values.putAll(partitionAnswer.map());
            this.dataReceived = true;
            unstashAll();
        }
        case Print print -> {
            if (print.start() != getSelf()) {
                System.out.println("Node " + id);
                System.out.println("\tnext: " + next);
                for (Object key : values.keySet()) {
                    System.out.printf("\t%s [%d] => %s%n", key, key.hashCode(), values.get(key));
                }
                if (print.start() == null) {
                    next.tell(new Print(getSelf()), getSelf());
                } else {
                    next.tell(print, getSelf());
                }
            }
        }
        default -> {
            System.out.println("UnHandled Message Received");
            unhandled(msg);
        }
        }
    }

    // from < key <= to (with modulo arithmetic)
    private boolean between(int key, int from, int to) {
        return ((from < to)  && ((from < key) && (key <= to)))
            || ((from >= to) && ((from < key) || (key <= to)));
    }
}
