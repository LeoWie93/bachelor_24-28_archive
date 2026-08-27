package ch.fhnw.ds.networking.io;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class OOSServer {

    public static void main(String[] args) throws IOException {
        int port = 1234;
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Startet Echo Server on port " + port);
            while (true) {
                Socket s = server.accept();
                Thread t = new Thread(() -> {
                    try (s; ObjectInputStream ois = new ObjectInputStream(s.getInputStream())) {
                        Object x = ois.readObject();
                        if (x instanceof Deposit) {
                            System.out.println(((Deposit) x).getAccount());
                            System.out.println(((Deposit) x).getAmount());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    System.out.println("done serving " + s);
                });
                t.start();
            }
        }
    }
}
