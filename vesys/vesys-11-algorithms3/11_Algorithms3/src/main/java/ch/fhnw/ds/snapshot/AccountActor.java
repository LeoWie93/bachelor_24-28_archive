package ch.fhnw.ds.snapshot;

import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.ActorRef;

import ch.fhnw.ds.snapshot.Bank.GetValue;
import ch.fhnw.ds.snapshot.Bank.Transfer;

public class AccountActor extends AbstractActor {
    private int balance;

    public AccountActor(int balance) {
        if (balance < 0) throw new IllegalArgumentException();
        this.balance = balance;
        System.out.printf("%s Initial Balance: %d%n", getSelf().path().name(), balance);
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder().matchAny(t -> onReceive(t)).build();
    }

    private void onReceive(Object msg) {
        switch (msg) {
        case Transfer(var ref, var amount) -> {
            balance -= amount;
            tell(ref, amount, getSelf());
        }
        case Integer amount -> {
            balance += amount;
        }
        case GetValue get -> {
            getSender().tell(balance, getSelf());
        }
        default -> {
            System.out.println("UnHandled Message Received");
            unhandled(msg);
        }
        }
    }

    private void tell(ActorRef to, Object msg, ActorRef from) {
        // System.out.printf("%s => %s [%s]%n", from, to, msg);
        to.tell(msg, from);
    }

}