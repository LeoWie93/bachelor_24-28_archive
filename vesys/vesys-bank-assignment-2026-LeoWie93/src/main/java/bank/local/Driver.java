/*
 * Copyright (c) 2026 Fachhochschule Nordwestschweiz (FHNW)
 * All Rights Reserved.
 */

package bank.local;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import bank.InactiveException;
import bank.OverdrawException;

public class Driver implements bank.BankDriver {
    private Bank bank = null;

    @Override
    public void connect(String[] args) {
        bank = new Bank();
        System.out.println("connected...");
    }

    @Override
    public void disconnect() {
        bank = null;
        System.out.println("disconnected...");
    }

    @Override
    public bank.Bank getBank() {
        return bank;
    }

    public static class Bank implements bank.Bank {

        private final Map<String, Account> accounts = new HashMap<>();

        @Override
        public Set<String> getAccountNumbers() {
            return this.accounts.entrySet().stream()
                    .filter(stringAccountEntry -> stringAccountEntry.getValue().isActive())
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());
        }

        @Override
        public String createAccount(String owner) {
            long ownerAccountCount = this.accounts.values().stream().filter(acc -> acc.getOwner().equals(owner)).count();
            String accountNumber = owner.replace(" ", "-") + "-" + ownerAccountCount;
            Account account = new Account(owner, accountNumber);
            this.accounts.put(account.getNumber(), account);
            return account.getNumber();
        }

        @Override
        public boolean closeAccount(String number) throws IOException {
            Account account = this.accounts.get(number);

            if (account == null) {
                throw new IOException("Account does not exist");
            }

            if (!account.isActive()) {
                throw new IOException("Account already closed");
            }

            if (account.getBalance() > 0) {
                return false;
            }

            account.setActive(false);
            return true;
        }

        @Override
        public bank.Account getAccount(String number) {
            return accounts.get(number);
        }

        @Override
        public void transfer(bank.Account from, bank.Account to, double amount)
                throws IOException, InactiveException, OverdrawException {

            from.withdraw(amount);
            try {
                to.deposit(amount);
            } catch (Exception e) {
                from.deposit(amount);
                throw e;
            }
        }
    }

    public static class Account implements bank.Account {
        private final String number;
        private final String owner;
        private double balance;
        private boolean active = true;

        private Account(String owner, String accountNumber) {
            this.owner = owner;
            this.number = accountNumber;
        }

        @Override
        public double getBalance() {
            return balance;
        }

        @Override
        public String getOwner() {
            return owner;
        }

        @Override
        public String getNumber() {
            return number;
        }

        @Override
        public boolean isActive() {
            return active;
        }

        private void setActive(boolean value) {
            this.active = value;
        }

        @Override
        public void deposit(double amount) throws InactiveException, IllegalArgumentException {
            if (!this.isActive()) {
                throw new InactiveException();
            }
            if (amount < 0) {
                throw new IllegalArgumentException();
            }

            this.balance += amount;
        }

        @Override
        public void withdraw(double amount) throws InactiveException, IllegalArgumentException, OverdrawException {
            if (!this.isActive()) {
                throw new InactiveException();
            }

            if (amount < 0) {
                throw new IllegalArgumentException();
            }

            if (this.balance < amount) {
                throw new OverdrawException();
            }

            this.balance -= amount;
        }
    }
}