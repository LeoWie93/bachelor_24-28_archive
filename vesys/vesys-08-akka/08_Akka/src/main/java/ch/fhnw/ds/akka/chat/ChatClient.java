package ch.fhnw.ds.akka.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;

import akka.actor.AbstractActor;
import akka.actor.ActorRef;
import akka.actor.ActorSelection;
import akka.actor.ActorSystem;
import akka.actor.Props;

public class ChatClient {

    public static void main(String[] args) {
        System.out.print("Username: ");
        String username = readLine();

        Config config = ConfigFactory
                .parseString("akka.remote.artery.canonical.port=0")
                .withFallback(ConfigFactory.load().getConfig("ChatConfig"));
//      Config config = ConfigFactory.load().getConfig("ChatConfig");
        System.out.println(config);

        ActorSystem system = ActorSystem.create("ChatApplication", config);
        ActorRef client = system.actorOf(Props.create(ChatActor.class), "ChatActor");
        System.out.println("Started Chat Client");

        ActorSelection serverActor = system.actorSelection("akka://ChatApplication@127.0.0.1:2552/user/ChatServer");
        // ActorSelection serverActor = system.actorSelection("akka://ChatApplication@86.119.38.130:2552/user/ChatServer");
        // ActorSelection serverActor = system.actorSelection("akka://ChatApplication@10.35.147.29:2552/user/ChatServer");

        serverActor.tell(new LoginMessage(username), client);
        while (true) {
            String message = readLine();
            if (message.trim().equals("exit")) {
                serverActor.tell(new LogoutMessage(username), client);
                break;
            }
            serverActor.tell(new TextMessage(username, message), client);
        }
    }

    static class ChatActor extends AbstractActor {

        @Override
        public Receive createReceive() {
            return receiveBuilder()
                    .match(String.class, event -> System.out.println("> " + event))
                    .match(LogoutMessage.class, event -> getContext().system().terminate())
                    .matchAny(event -> {
                        System.out.println("Unhandled Message Received");
                        unhandled(event);
                    })
                    .build();
        }

    }

    private static String readLine() {
        try {
            return new BufferedReader(new InputStreamReader(System.in)).readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

}
