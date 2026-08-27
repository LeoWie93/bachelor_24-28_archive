package ch.fhnw.ds.networking.io;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serial;
import java.time.LocalDate;

@SuppressWarnings({ "serial", "unused" })
class Deposit implements java.io.Serializable {
//  @Serial
//  static final long serialVersionUID = 7064159111968756472L;

    private int account;
    private double amount;

//  int x = 100;
//  LocalDate date = LocalDate.now();

    Deposit(int account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    public int getAccount() { return account; }
    public double getAmount() { return amount; }

//    @Serial
//    private void readObject(ObjectInputStream stream) throws IOException, ClassNotFoundException {
//        System.err.println("Deposit.readObject called");
//        ObjectInputStream.GetField fields = stream.readFields();
////      x = fields.get("x", 101);
//        account = fields.get("account", 0);
//        amount = fields.get("amount", 0.0);
//        date = (LocalDate) fields.get("date", LocalDate.now());
//    }

}

/*
cd C:\Documents\Kurse\DistributedSystems\Teaching\vesys\02_Networking2\bin\main
serialver ch.fhnw.ds.networking.io.Deposit
*/
