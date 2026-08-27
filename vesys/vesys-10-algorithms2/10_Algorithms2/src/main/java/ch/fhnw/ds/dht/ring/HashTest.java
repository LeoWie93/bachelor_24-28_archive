package ch.fhnw.ds.dht.ring;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ActorSystem;
import org.apache.pekko.actor.Props;
import org.apache.pekko.pattern.Patterns;
import org.apache.pekko.util.Timeout;
import scala.concurrent.Await;
import scala.concurrent.Future;
import scala.concurrent.duration.Duration;

public class HashTest {
	
    record Put(Object key, Object value) { }
    record Put2(Object key, Object value, int previousId) {}
    record Get(Object key) {}
    record Get2(Object key, int previousId, int counter) {}
    record Result(int id, Object value, int counter) {}
    record SetNext(int nextId, ActorRef next) {}
    record AddNode(int newId, ActorRef newActor) {}
    record Partition(int id) {} // return all elements <= id
    record PartitionAnswer(Map<Object, Object> map) {}
    record Print(ActorRef start) {}

    static final int N = 1; // size of the ring, i.e. number of nodes, N >= 1

    public static void main(String[] args) throws Exception {
        ActorSystem as = ActorSystem.create();
        Random r = new Random();

        Set<Integer> keys = new HashSet<>();
        int id = r.nextInt();
        keys.add(id);
        ActorRef a0 = as.actorOf(Props.create(HashNode.class, id), "Node:" + id);
        a0.tell(new SetNext(id, a0), null);
        a0.tell(new PartitionAnswer(Map.of()), null);

        for (int i = 1; i < N; i++) {
            do {
                id = r.nextInt();
            } while (keys.contains(id));
            keys.add(id);
            ActorRef a = as.actorOf(Props.create(HashNode.class, id), "Node:" + id);
            a0.tell(new AddNode(id, a), null);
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

            case "node": // looks up which node is responsible for a given key
                if (!enoughArguments(cmd, 1)) break;
                res = Patterns.ask(a0, new Get(new Object() {
                    public int hashCode() { return Integer.parseInt(cmd[1]); }
                }), timeout);
                result = Await.result(res, Duration.Inf());
                System.out.println(result);
                break;

            case "add":
                if (cmd.length > 1) {
                    id = Integer.parseInt(cmd[1]);
                } else {
                    id = r.nextInt();
                }
                while (keys.contains(id)) id = r.nextInt();

                ActorRef newActor = as.actorOf(Props.create(HashNode.class, id), "Node:" + id);
                a0.tell(new AddNode(id, newActor), null);
                keys.add(id);
                System.out.println("new node with id " + id);
                break;

            case "print":
                a0.tell(new Print(null), null);
                break;

            case "size":
                System.out.printf("%d nodes%n", keys.size());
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

}
