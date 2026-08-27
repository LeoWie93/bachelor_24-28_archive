package ch.fhnw.ds.dht.chord;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ActorSystem;
import org.apache.pekko.actor.Props;
import org.apache.pekko.actor.ReceiveTimeout;
import org.apache.pekko.pattern.Patterns;
import org.apache.pekko.util.Timeout;
import scala.concurrent.Await;
import scala.concurrent.Future;
import scala.concurrent.duration.Duration;

public class HashTest {
	
    record Put(Object key, Object value) {}
    record Put2(Object key, Object value) {}
    record Get(Object key, int counter) {
        public Get(Object key) { this(key, 0); }
    }
    record Get2(Object key, int counter) {}
    record Path(int hash, List<Integer> path) {}
    record Path2(int hash, List<Integer> path) {}
    record Result(int id, Object key, Object value, int counter) {}
    record Partition(int id) {}
    record PartitionAnswer(Map<Object, Object> map) {}
    record Print() {}

    static int N = 1000;    // size of the ring, i.e. number of nodes, >= 2
    static int K = 32;      // 1..32 (size of the finger table)

    static ActorRef a0;     // query node

    public static void main(String[] args) throws Exception {
        ActorSystem as = ActorSystem.create();
        Random r = new Random();

        TreeMap<Integer, ActorRef> actors = new TreeMap<>();
        for (int i = 0; i < N; i++) {
            int id = hashCode(r.nextInt());
            actors.put(id, as.actorOf(Props.create(HashNode.class, id), "Node:" + id));
        }
        a0 = actors.firstEntry().getValue();
        System.out.println("a0 = " + a0);

//        N = 6;
//        K = 6;
//        List<Integer> list = List.of(11, 23, 30, 45, 60, 4);
//        TreeMap<Integer, ActorRef> actors = new TreeMap<>();
//        for (int i = 0; i < N; i++) {
//            int id = list.get(i);
//            actors.put(id, as.actorOf(Props.create(HashNode.class, id), "Node:" + id));
//        }
//        a0 = actors.get(list.get(0));
//        System.out.println("a0 = " + a0);

        var keySet = actors.navigableKeySet();
        for (int key : keySet) {
            var fingerTable = getFingerTable(actors, key);
            actors.get(key).tell(fingerTable, null);
        }

        Timeout timeout = new Timeout(5, TimeUnit.SECONDS);
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        boolean exit = false;
        while (!exit) {
            String input = stdin.readLine();
            String[] cmd = input.split(" ");
            switch (cmd[0]) {

            case "get":
                if (!enoughArguments(cmd, 1)) break;
                Future<Object> res = Patterns.ask(a0, new Get(cmd[1]), timeout);
                Object result = Await.result(res, Duration.Inf());
                System.out.println(result);
                break;

            case "put":
                if (!enoughArguments(cmd, 2)) break;
                a0.tell(new Put(cmd[1], cmd[2]), null);
                break;

            case "path":
                if (!enoughArguments(cmd, 1)) break;
                res = Patterns.ask(a0, new Path(Integer.parseInt(cmd[1]), List.of()), timeout);
                result = Await.result(res, Duration.Inf());
                System.out.println(result);
                break;

            case "start":
                if (cmd.length > 1) {
                    a0 = actors.getOrDefault(Integer.parseInt(cmd[1]), a0);
                }
                System.out.println("a0 = " + a0);
                break;

            case "add":
                int id;
                if (cmd.length > 1) {
                    id = Integer.parseInt(cmd[1]);
                } else {
                    id = hashCode(r.nextInt());
                }
                while (actors.get(id) != null) id = hashCode(r.nextInt());

                var keys = actors.navigableKeySet();
                var succ = keys.ceiling(id);
                if (succ == null) succ = keys.first();
                var prev = keys.floor(id);
                if (prev == null) prev = keys.last();

                ActorRef prevActor = actors.get(prev);
                ActorRef newActor = as.actorOf(Props.create(HashNode.class, id), "Node:" + id);
                actors.put(id, newActor);

                prevActor.tell(getFingerTable(actors, prev), null);
                newActor.tell(getFingerTable(actors, id), null);

                actors.get(succ).tell(new Partition(id), newActor);
                System.out.println("new node with id " + id);
                break;

            case "stabilize":
                actors.values().forEach(a -> a.tell(new ReceiveTimeout() { }, null));
                break;

            case "print":
                if (cmd.length == 1) {
                    actors.values().forEach(a -> a.tell(new Print(), null));
                } else {
                    id = Integer.parseInt(cmd[1]);
                    ActorRef ref = actors.get(id);
                    if (ref != null) {
                        ref.tell(new Print(), null);
                    } else {
                        System.out.printf("Node %d does not exist%n", id);
                    }
                }
                break;

            case "size":
                System.out.printf("%d nodes%n", actors.size());
                break;

            case "exit":
            case "quit":
                exit = true;
                break;

            default:
                System.out.println("Command not understood: " + input);
            }
        }

        as.terminate();
    }

    private static boolean enoughArguments(String[] cmd, int n) {
        if (cmd.length - 1 < n) {
            System.err.printf("Not enougth arguments, %s requires %d args%n", cmd[0], n);
        }
        return cmd.length - 1 >= n;
    }

    private static TreeMap<Integer, ActorRef> getFingerTable(TreeMap<Integer, ActorRef> actors, int key) {
        var keySet = actors.navigableKeySet();
        var fingerTable = new TreeMap<Integer, ActorRef>();
        int dx = 1;
        for (int k = 0; k < K; k++) {
            int hash = (key + dx);
            if (HashTest.K < 32) {
                hash = hash % (1 << HashTest.K);
            }
            var succ = keySet.ceiling(hash);
            if (succ == null) succ = keySet.first();
            if (k == 0) { // first successor
                actors.get(key).tell(succ, null);
            }

            fingerTable.put(succ, actors.get(succ));
            dx = dx << 1;
        }
        return fingerTable;
    }

    static int hashCode(Object obj) {
        int h = obj.hashCode();
        if (HashTest.K < 32) {
            h = h % (1 << HashTest.K);
            if (h < 0)
                h += 1 << HashTest.K;
        }
        return h;
    }
}
