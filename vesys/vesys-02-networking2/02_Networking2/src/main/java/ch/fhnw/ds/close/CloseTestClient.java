/*
 * Copyright (c) 2026 Fachhochschule Nordwestschweiz (FHNW)
 * All Rights Reserved.
 */

package ch.fhnw.ds.close;

import java.io.OutputStream;
import java.net.Socket;
import java.util.Formatter;

public class CloseTestClient {

    public static void main(String[] args) throws Exception {
        final String msg = "This is a line %3d of a long message sent over TCP/IP to the server.\n";
        final int n = 500;

        String host = "localhost";
        int port = 55555;
        if (args.length > 0) {
            host = args[0];
        }
        if (args.length > 1) {
            port = Integer.parseInt(args[1]);
        }

        Socket s = new Socket(host, port);
        System.out.println("sending data to " + s);

        // class Formatter formats data to a given out stream
//        try (
//                OutputStream out = s.getOutputStream();
//                Formatter formatter = new Formatter(out)
//        ) {
//            for (int i = 0; i < n; i++) {
//                formatter.format(msg, i);
//            }
//        }

        OutputStream out = s.getOutputStream();
        try(Formatter formatter = new Formatter(out)){
            for (int i = 0; i < n; i++) {
                formatter.format(msg, i);
            }

            System.out.println("done.");
        }
    }
}
