package ch.fhnw.ds.dht.chord;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ReceiveTimeout;
import ch.fhnw.ds.dht.chord.HashTest.Get;
import ch.fhnw.ds.dht.chord.HashTest.Get2;
import ch.fhnw.ds.dht.chord.HashTest.Partition;
import ch.fhnw.ds.dht.chord.HashTest.PartitionAnswer;
import ch.fhnw.ds.dht.chord.HashTest.Path;
import ch.fhnw.ds.dht.chord.HashTest.Path2;
import ch.fhnw.ds.dht.chord.HashTest.Print;
import ch.fhnw.ds.dht.chord.HashTest.Put;
import ch.fhnw.ds.dht.chord.HashTest.Put2;
import ch.fhnw.ds.dht.chord.HashTest.Result;
import scala.concurrent.duration.Duration;

public class HashNode extends AbstractActor {
    private final int id;

    private int next;
    private TreeMap<Integer, ActorRef> fingerTable;
    private TreeMap<Integer, ActorRef> fingerTable2; // used for stabilization
    private int counter;

    private final Map<Object, Object> values = new HashMap<>();

    public HashNode(int id) {
        this.id = id;
    }

    @Override
    public void preStart() throws Exception {
        getContext().setReceiveTimeout(Duration.create(10, TimeUnit.SECONDS));
        super.preStart();
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder().matchAny(t -> onReceive(t)).build();
    }

    @SuppressWarnings("unchecked")
    private void onReceive(Object msg) {
        switch (msg) {
        case TreeMap<?, ?> fingerTable -> {
            this.fingerTable = (TreeMap<Integer, ActorRef>)fingerTable;
        }
        case Integer next -> {
            this.next = next;
        }
        case Put put -> {
            int hash = hashCode(put.key());
            // System.out.printf("Put of %s at %s%n", hash, id);
            if (between(hash, id, next)) {
                fingerTable.get(next).tell(new Put2(put.key(), put.value()), getSelf());
            } else {
                var set = fingerTable.navigableKeySet();
                var prev = set.lower(hash);
                if (prev == null) prev = set.last();
                fingerTable.get(prev).tell(put, getSelf());
            }
        }
        case Put2 put2 -> {
            values.put(put2.key(), put2.value());
        }
        case Get get -> {
            int hash = hashCode(get.key());
            // System.out.printf("Lookup of %s at %s%n", hash, id);
            if (between(hash, id, next)) {
                fingerTable.get(next).tell(new Get2(get.key(), get.counter() + 1), getSender());
            } else {
                var set = fingerTable.navigableKeySet();
                var prev = set.lower(hash);
                if (prev == null) prev = set.last();
                fingerTable.get(prev).tell(new Get(get.key(), get.counter() + 1), getSender());
            }
        }
        case Get2 get2 -> {
            getSender().tell(new Result(this.id, get2.key(), values.get(get2.key()), get2.counter()), getSelf());
        }
        case Path pathMsg -> {
            List<Integer> path = new ArrayList<>();
            path.addAll(pathMsg.path());
            path.add(id);
            if (between(pathMsg.hash(), id, next)) {
                fingerTable.get(next).tell(new Path2(pathMsg.hash(), path), getSender());
            } else {
                var set = fingerTable.navigableKeySet();
                var prev = set.lower(pathMsg.hash());
                if (prev == null) prev = set.last();
                fingerTable.get(prev).tell(new Path(pathMsg.hash(), path), getSender());
            }
        }
        case Path2 path2 -> {
            List<Integer> path = new ArrayList<>();
            path.addAll(path2.path());
            path.add(id);
            getSender().tell(new Path2(path2.hash(), path), getSelf());
        }
        case Partition partition -> {
            Map<Object, Object> res = new HashMap<>();
            var it = values.entrySet().iterator();
            while (it.hasNext()) {
                var entry = it.next();
                var hash = hashCode(entry.getKey());
                if (!between(hash, partition.id(), this.id)) {
                    res.put(entry.getKey(), entry.getValue());
                    it.remove();
                }
            }
            getSender().tell(new PartitionAnswer(res), getSelf());
        }
        case PartitionAnswer partitionAnswer -> {
            System.out.printf("moved %d values to node %d%n", partitionAnswer.map().size(), id);
            values.putAll(partitionAnswer.map());
        }
        case Print print -> {
            synchronized (System.out) {
                System.out.println("Node " + id);
                System.out.println("\tnext: " + next);
                System.out.println("\tfingertable:");
                for (var e : fingerTable.entrySet()) {
                    System.out.printf("\t\t%s: %s%n", e.getKey(), e.getValue());
                }
                for (Object key : values.keySet()) {
                    System.out.printf("\t%s [%d] => %s%n", key, hashCode(key), values.get(key));
                }
            }
        }
        case ReceiveTimeout timeout -> {
            if (HashTest.a0 == self()) System.out.println("stabilization");
            fingerTable2 = new TreeMap<Integer, ActorRef>();
            counter = 0;

            ActorRef ref = fingerTable.get(next);
            int dx = 1;
            for (int k = 0; k < HashTest.K; k++) {
                final int hash = hashCode(id + dx);
                ref.tell(new Get(new Object() {
                    public int hashCode() { return hash; }
                }), getSelf());
                dx = dx << 1;
            }
        }
        case Result result -> {
            fingerTable2.put(result.id(), getSender());
            if (++counter == HashTest.K) {
                this.fingerTable = fingerTable2;
                fingerTable2 = null;
            }
        }
        default -> {
            System.out.println("UnHandled Message Received");
            unhandled(msg);
        }
        }
    }

    private int hashCode(Object key) {
        return HashTest.hashCode(key);
    }

    // from < key <= to (with modulo arithmetic)
    private boolean between(int key, int from, int to) {
        return ((from < to)  && ((from < key) && (key <= to))) 
            || ((from >= to) && ((from < key) || (key <= to)));
    }

}