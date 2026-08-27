package bank;

import java.io.IOException;

import bank.sockets.Driver;

public class Client {

    public static void main(String[] args) throws IOException {
        Driver driver = new Driver();
        driver.connect(new String[]{"localhost", "10000"});

        Bank bank = driver.getBank();

        System.out.println("Create account");
        String accountNumber = bank.createAccount("Test");
        System.out.println(accountNumber);

        System.out.println("Create account");
        accountNumber = bank.createAccount("Test");
        System.out.println(accountNumber);

        System.out.println("Get account");
        System.out.println(bank.getAccount(accountNumber).getOwner());

        System.out.println("Get account numbers");
        System.out.println(bank.getAccountNumbers());

        System.out.println("Close account");
        System.out.println(bank.closeAccount(accountNumber));
        System.out.println("Close account again");
        System.out.println(bank.closeAccount(accountNumber));


        driver.disconnect();
    }
}
