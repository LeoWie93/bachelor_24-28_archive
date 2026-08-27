package ch.fhnw.ds.akka.echo;

import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;

import akka.actor.AbstractActor;
import akka.actor.ActorSystem;
import akka.actor.Props;

public class EchoServer {

    public static void main(String[] args) {
        Config config = ConfigFactory.load().getConfig("EchoServer");
        ActorSystem system = ActorSystem.create("EchoApplication", config);
        system.actorOf(Props.create(EchoActor.class), "EchoServer");
        System.out.println("Started Echo Server");
    }

    static class EchoActor extends AbstractActor {

        @Override
        public Receive createReceive() {
            return receiveBuilder().matchAny(msg -> {
                switch (msg) {
                case String txt -> {
                    System.out.printf("received %s from %s%n", txt, getSender());
                    getSender().tell("Echo: " + txt, getSelf());
                }
                default -> {
                    System.out.println("Unhandled Message Received");
                    unhandled(msg);
                }
                }
            }).build();
        }
    }

}
