package ch.fhnw.ds.networking.io;

import java.io.ObjectOutputStream;
import java.net.Socket;

public class OOSClient {

    public static void main(String[] args) throws Exception {
        String host = "localhost";
        int port = 1234;

        try (Socket s = new Socket(host, port)) {
            System.out.println("connected to " + s.getRemoteSocketAddress());
            try (ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream())) {
               oos.writeObject(new Deposit(1234, 30.50));
            }
        }
        System.out.println("done.");
    }
}
