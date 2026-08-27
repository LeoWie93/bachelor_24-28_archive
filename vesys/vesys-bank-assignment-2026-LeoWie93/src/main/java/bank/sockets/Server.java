package bank.sockets;

import bank.*;
import bank.local.Driver;
import org.json.JSONObject;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    public static void main(String[] args) throws IOException {
        System.out.println("started " + Arrays.toString(args));

        try (ServerSocket server = new ServerSocket(10000)) {

            Driver.Bank bank = new Driver.Bank();
            ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor();
            while (true) {
                Socket s = server.accept();
                System.out.println("Accepted connection");

                pool.execute(() -> {
                    try (
                            DataInputStream in = new DataInputStream(s.getInputStream());
                            DataOutputStream out = new DataOutputStream(s.getOutputStream())
                    ) {
                        //TODO error handling of json structure
                        while (true) {
                            System.out.println("listening to socket");
                            JSONObject data = new JSONObject(in.readUTF());
                            int id = data.getInt("id");

                            JSONObject res = new JSONObject();

                            // TODO implement Strategy pattern `res = strategy.apply(bank,data)` as an idea
                            if (id == BankOperations.CREATE_ACCOUNT.getValue()) {
                                String owner = data.getString("owner");
                                String accountNumber = bank.createAccount(owner);

                                res.put("status", OperationResultStatus.SUCCESS.getValue());
                                res.put("accountNumber", accountNumber);
                            } else if (id == BankOperations.CLOSE_ACCOUNT.getValue()) {
                                String accountNumber = data.getString("accountNumber");
                                try {
                                    boolean accountClosed = bank.closeAccount(accountNumber);
                                    res.put("status", OperationResultStatus.SUCCESS.getValue());
                                    res.put("accountClosed", accountClosed);
                                } catch (IOException e) {
                                    res.put("status", OperationResultStatus.IOEXCEPTION.getValue());
                                    res.put("error", e.getMessage());
                                }
                            } else if (id == BankOperations.GET_ACCOUNT_NUMBERS.getValue()) {
                                Set<String> accountNumbers = bank.getAccountNumbers();

                                res.put("status", OperationResultStatus.SUCCESS.getValue());
                                res.put("accountNumbers", accountNumbers);
                            } else if (id == BankOperations.GET_ACCOUNT.getValue()) {
                                String accountNumber = data.getString("accountNumber");
                                var account = bank.getAccount(accountNumber);
                                if (account != null) {
                                    JSONObject jsonAccount = new JSONObject();
                                    jsonAccount.put("number", account.getNumber());
                                    jsonAccount.put("owner", account.getOwner());
                                    jsonAccount.put("balance", account.getBalance());
                                    jsonAccount.put("active", account.isActive());

                                    res.put("status", OperationResultStatus.SUCCESS.getValue());
                                    res.put("account", jsonAccount);
                                } else {
                                    res.put("status", OperationResultStatus.IOEXCEPTION.getValue());
                                    res.put("error", "Account does not exist");
                                }
                            } else if (id == BankOperations.ACCOUNT_IS_ACTIVE.getValue()) {
                                String accountNumber = data.getString("accountNumber");
                                try {
                                    Account account = bank.getAccount(accountNumber);
                                    res.put("isActive", account.isActive());
                                    res.put("status", OperationResultStatus.SUCCESS.getValue());
                                } catch (Exception e) {
                                    res.put("error", e);
                                    res.put("status", OperationResultStatus.IOEXCEPTION.getValue());
                                }
                            } else if (id == BankOperations.ACCOUNT_DEPOSIT.getValue()) {
                                String accountNumber = data.getString("accountNumber");
                                int amount = data.getInt("amount");
                                System.out.println(amount);
                                try {
                                    Account account = bank.getAccount(accountNumber);
                                    account.withdraw(amount);
                                    res.put("status", OperationResultStatus.SUCCESS.getValue());
                                } catch (IllegalArgumentException e) {
                                    res.put("error", e);
                                    res.put("status", OperationResultStatus.ILLEGAL_ARGUMENT.getValue());
                                } catch (InactiveException e) {
                                    res.put("error", e);
                                    res.put("status", OperationResultStatus.INACTIVE_ACCOUNT.getValue());
                                } catch (OverdrawException e) {
                                    res.put("error", e);
                                    res.put("status", OperationResultStatus.OVERDRAW.getValue());
                                }
                            } else {
                                throw new IOException("Invalid command received");
                            }

                            out.writeUTF(res.toString());
                        }
                    } catch (IOException e) {
                        System.err.println(e.getMessage());
                        try {
                            s.close();
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                });
            }
        }
    }
}
