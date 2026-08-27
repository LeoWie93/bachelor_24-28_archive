package bank.actor;

import akka.actor.AbstractActor;
import akka.actor.ActorRef;
import akka.actor.ActorSystem;
import akka.actor.Props;
import bank.local.Driver;
import bank.actor.records.*;
import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * LOST MESSAGE HANDLING: "not needed" for local testing
 */
public class Server {
    static private final Driver.Bank bank = new Driver.Bank();
    static private final Map<String, ActorRef> sessions = new HashMap<>();

    public static void main(String[] args) {
        Config config = ConfigFactory.load().getConfig("BankConfig");
        ActorSystem system = ActorSystem.create("BankApplication", config);
        system.actorOf(Props.create(BankActor.class), "BankServer");

        System.out.println("Started Bank Application");
    }

    static class BankActor extends AbstractActor {

        @Override
        public Receive createReceive() {
            return receiveBuilder()
                    .match(RegisterToBankRequest.class, this::registerToBank)
                    .match(GetAccountRequest.class, this::getAccount)
                    .matchAny(msg ->
                            System.err.println("Received unknown message: " + msg.toString()))
                    .build();
        }

        private void registerToBank(RegisterToBankRequest dto) {
            String clientId = dto.clientId();
            sessions.put(clientId, getSender());
            System.out.println(clientId + " connected.");
            getSelf().tell(new RegisterToBankResponse(true), getSender());
            //handle already registered case
            //sessions.containsKey(dto.clientId())
        }

        private void getAccount(GetAccountRequest dto) {
            var account = bank.getAccount(dto.accountNumber());
            if (account == null) {
                getSelf().tell(new GetAccountResponse(null, new IOException("Account does not exist")), getSender());
            }

            getSelf().tell(new GetAccountResponse(account, null), getSender());
        }

        @Override
        public void preStart() throws Exception {
            System.out.printf("preStart on %s [%s]\n", this.getClass().getSimpleName(), System.identityHashCode(this));
            super.preStart();
        }

        @Override
        public void postStop() throws Exception {
            System.out.printf("postStop on %s [%s]\n", this.getClass().getSimpleName(), System.identityHashCode(this));
            super.postStop();
        }
    }
}
