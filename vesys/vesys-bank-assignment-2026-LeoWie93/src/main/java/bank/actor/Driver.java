package bank.actor;

import bank.Bank;

import java.io.IOException;

public class Driver implements bank.BankDriver{
    @Override
    public void connect(String[] strings) throws IOException {

    }

    @Override
    public void disconnect() throws IOException {

    }

    @Override
    public Bank getBank() {
        return null;
    }
}
