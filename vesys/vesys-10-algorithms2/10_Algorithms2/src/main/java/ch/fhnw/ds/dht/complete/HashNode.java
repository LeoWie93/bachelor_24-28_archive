package ch.fhnw.ds.dht.complete;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.ActorRef;
import ch.fhnw.ds.dht.complete.HashTest.AddNode;
import ch.fhnw.ds.dht.complete.HashTest.Get;
import ch.fhnw.ds.dht.complete.HashTest.Get2;
import ch.fhnw.ds.dht.complete.HashTest.Partition;
import ch.fhnw.ds.dht.complete.HashTest.PartitionAnswer;
import ch.fhnw.ds.dht.complete.HashTest.Print;
import ch.fhnw.ds.dht.complete.HashTest.Put;
import ch.fhnw.ds.dht.complete.HashTest.Put2;
import ch.fhnw.ds.dht.complete.HashTest.Result;

public class HashNode extends AbstractActor {
    private final int id;

    // references to all actors (routing table)
    private final TreeMap<Integer, ActorRef> actors = new TreeMap<>();

    // data stored in this node
    private final Map<Object, Object> values = new HashMap<>();

    public HashNode(int id) {
        this.id = id;
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder().matchAny(t -> onReceive(t)).build();
    }

    @SuppressWarnings("unchecked")
    private void onReceive(Object msg) {
        switch (msg) {
        case Map<?,?> actors -> {
            this.actors.putAll((Map<Integer, ActorRef>)actors);
        }
        case Put put -> {
            var keys = actors.navigableKeySet();
            var key = keys.ceiling(put.key().hashCode());
            if (key == null) key = keys.first();
            actors.get(key).tell(new Put2(put.key(), put.value()), getSender());
        }
        case Put2 put2 -> {
            values.put(put2.key(), put2.value());
        }
        case Get get -> {
            var keys = actors.navigableKeySet();
            var key = keys.ceiling(get.key().hashCode());
            if (key == null) key = keys.first();
            actors.get(key).tell(new Get2(get.key()), getSender());
        }
        case Get2 get2 -> {
            getSender().tell(new Result(this.id, values.get(get2.key())), getSelf());
        }
        case AddNode add -> {
            actors.put(add.id(), add.actor());
        }
        case Partition partition -> {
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
        }
        case PartitionAnswer partitionAnswer -> {
            System.out.printf("added %d values to node %d%n", partitionAnswer.map().size(), id);
            values.putAll(partitionAnswer.map());
        }
        case Print print -> {
            synchronized (System.out) {
                System.out.println("Node " + id);
                for (Object key : values.keySet()) {
                    System.out.printf("\t%s [%d] => %s%n", key, key.hashCode(), values.get(key));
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