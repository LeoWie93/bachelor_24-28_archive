package bank.sockets;

import bank.*;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.*;

public class Driver implements bank.BankDriver {

    private Bank bank;
    private Socket connection;
    private DataInputStream socketIn;
    private DataOutputStream socketOut;
    private InetAddress inetAddress;
    private int port;

    @Override
    public void connect(String[] args) throws IOException {
        System.out.println("connect called with arguments " + Arrays.deepToString(args));
        if (args.length < 2) {
            throw new IOException(String.format("Only %d arguments provided. Host and Port are needed.", args.length));
        }

        try {
            this.inetAddress = InetAddress.getByName(args[0]);
            this.port = Integer.parseInt(args[1]);
            this.connection = new Socket(this.inetAddress, this.port);
            this.socketIn = new DataInputStream(this.connection.getInputStream());
            this.socketOut = new DataOutputStream(this.connection.getOutputStream());
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    @Override
    public void disconnect() throws IOException {
        this.connection.close(); // or is outputShutdown() and awaiting a close the way to go?
    }

    @Override
    public Bank getBank() {
        if (this.bank != null) {
            return this.bank;
        }

        // TODO move to its own file and pass in the driver
        this.bank = new BankProxy();
        return this.bank;
    }

    private void reconnect() throws IOException {
        try {
            this.connection = new Socket(this.inetAddress, this.port);
            this.socketIn = new DataInputStream(this.connection.getInputStream());
            this.socketOut = new DataOutputStream(this.connection.getOutputStream());
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    private JSONObject request(JSONObject data) throws IOException {
        if (this.connection.isClosed()) {
            reconnect();
        }

        try {
            this.socketOut.writeUTF(data.toString());
            return new JSONObject(this.socketIn.readUTF());
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    //TODO refactor this into an ResponseStatusHandler/Resolver?
    private Map<Integer, Class> statusExceptionMap = new HashMap<>(Map.of(
    ));

    private Account getAccountFromJsonObject(JSONObject jsonObject) throws JSONException {
        return new AccountProxy(
                jsonObject.getString("number"),
                jsonObject.getString("owner"),
                jsonObject.getDouble("balance"),
                jsonObject.getBoolean("active")
        );
    }

    class AccountProxy implements Account {
        private final String number;
        private final String owner;
        private double balance;
        private boolean active;

        AccountProxy(
                String number,
                String owner,
                double balance,
                boolean active
        ) {
            this.number = number;
            this.owner = owner;
            this.balance = balance;
            this.active = active;
        }

        @Override
        public String getNumber() throws IOException {
            return this.number;
        }

        @Override
        public String getOwner() throws IOException {
            return this.owner;
        }

        @Override
        public boolean isActive() throws IOException {
            JSONObject data = new JSONObject();
            data.put("id", BankOperations.ACCOUNT_IS_ACTIVE.getValue());
            data.put("accountNumber", this.getNumber());

            JSONObject response = request(data);
            int status = response.getInt("status");
            if (status == OperationResultStatus.IOEXCEPTION.getValue()) {
                throw new IOException(response.getString("error"));
            }

            return response.getBoolean("isActive");
        }

        @Override
        public void deposit(double amount) throws IOException, IllegalArgumentException, InactiveException {
            JSONObject data = new JSONObject();
            data.put("id", BankOperations.ACCOUNT_DEPOSIT.getValue());
            data.put("accountNumber", this.getNumber());
            data.put("amount", amount);

            JSONObject response = request(data);
            int status = response.getInt("status");

            if (status == OperationResultStatus.IOEXCEPTION.getValue()) {
                throw new IOException(response.getString("error"));
            }
            if (status == OperationResultStatus.ILLEGAL_ARGUMENT.getValue()) {
                throw new IllegalArgumentException(response.getString("error"));
            }
            if (status == OperationResultStatus.INACTIVE_ACCOUNT.getValue()) {
                throw new InactiveException(response.getString("error"));
            }
        }

        @Override
        public void withdraw(double amount) throws IOException, IllegalArgumentException, OverdrawException, InactiveException {
            JSONObject data = new JSONObject();
            data.put("id", BankOperations.ACCOUNT_WITHDRAW.getValue());
            data.put("accountNumber", this.getNumber());
            data.put("amount", amount);

            JSONObject response = request(data);
            int status = response.getInt("status");
            if (status == OperationResultStatus.IOEXCEPTION.getValue()) {
                throw new IOException(response.getString("error"));
            }
            if (status == OperationResultStatus.ILLEGAL_ARGUMENT.getValue()) {
                throw new IllegalArgumentException(response.getString("error"));
            }
            if (status == OperationResultStatus.OVERDRAW.getValue()) {
                throw new OverdrawException(response.getString("error"));
            }
            if (status == OperationResultStatus.INACTIVE_ACCOUNT.getValue()) {
                throw new InactiveException(response.getString("error"));
            }
        }

        @Override
        public double getBalance() throws IOException {
            return this.balance;
        }
    }

    class BankProxy implements Bank {

        @Override
        public String createAccount(String owner) throws IOException {
            JSONObject data = new JSONObject();
            data.put("id", BankOperations.CREATE_ACCOUNT.getValue());
            data.put("owner", owner);

            JSONObject response = request(data);
            int status = response.getInt("status");
            if (status == OperationResultStatus.IOEXCEPTION.getValue()) {
                throw new IOException(response.getString("error"));
            }

            return response.getString("accountNumber");
        }

        @Override
        public boolean closeAccount(String number) throws IOException {
            JSONObject data = new JSONObject();
            data.put("id", BankOperations.CLOSE_ACCOUNT.getValue());
            data.put("accountNumber", number);

            JSONObject response = request(data);
            int status = response.getInt("status");
            if (status == OperationResultStatus.IOEXCEPTION.getValue()) {
                throw new IOException(response.getString("error"));
            }

            return response.getBoolean("accountClosed");
        }

        @Override
        public Set<String> getAccountNumbers() throws IOException {
            JSONObject data = new JSONObject();
            data.put("id", BankOperations.GET_ACCOUNT_NUMBERS.getValue());

            JSONObject response = request(data);
            int status = response.getInt("status");
            if (status == OperationResultStatus.IOEXCEPTION.getValue()) {
                throw new IOException(response.getString("error"));
            }

            JSONArray accountNumbers = response.getJSONArray("accountNumbers");

            Set<String> numbers = new HashSet<>();
            for (int i = 0; i < accountNumbers.length(); i++) {
                numbers.add(accountNumbers.getString(i));
            }

            return numbers;
        }

        @Override
        public Account getAccount(String number) throws IOException {
            JSONObject data = new JSONObject();
            data.put("id", BankOperations.GET_ACCOUNT.getValue());
            data.put("accountNumber", number);

            JSONObject response = request(data);
            int status = response.getInt("status");
            if (status == OperationResultStatus.IOEXCEPTION.getValue()) {
                throw new IOException(response.getString("error"));
            }

            try {
                return getAccountFromJsonObject(response.getJSONObject("account"));
            } catch (Exception e) {
                throw new IOException("Broken account: " + e.getMessage());
            }
        }

        @Override
        public void transfer(Account a, Account b, double amount) throws IOException, IllegalArgumentException, OverdrawException, InactiveException {
            JSONObject data = new JSONObject();
            data.put("id", BankOperations.TRANSFER.getValue());

            data.put("from", a.getNumber());
            data.put("to", b.getNumber());
            data.put("amount", amount);

            JSONObject response = request(data);
            int status = response.getInt("status");
            if (status == OperationResultStatus.IOEXCEPTION.getValue()) {
                throw new IOException(response.getString("error"));
            }
            if (status == OperationResultStatus.ILLEGAL_ARGUMENT.getValue()) {
                throw new IllegalArgumentException(response.getString("error"));
            }
            if (status == OperationResultStatus.OVERDRAW.getValue()) {
                throw new OverdrawException(response.getString("error"));
            }
            if (status == OperationResultStatus.INACTIVE_ACCOUNT.getValue()) {
                throw new InactiveException(response.getString("error"));
            }

            //TODO do we need to update a and b or does the applications get them again?
        }
    }
}
