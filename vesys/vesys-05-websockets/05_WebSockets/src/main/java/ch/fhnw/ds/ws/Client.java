package ch.fhnw.ds.ws;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Date;

public class Client {

    public static void main(String[] args) throws Exception {
//      String host = "echo.websocket.org"; int port = 80;
        String host = "86.119.38.130"; int port = 8080;
//      String host = "localhost"; int port = 2222;
        @SuppressWarnings("resource")
        Socket s = new Socket(host, port);
        PrintWriter out = new PrintWriter(s.getOutputStream());
        out.print("GET / HTTP/1.1\r\n");
        out.printf("Host: %s:%d\r\n", host, port);
        out.print("Connection: Upgrade\r\n");
        out.print("Upgrade: websocket\r\n");
        out.print("Sec-Websocket-Key: mqn5Pm7wtXEX6BzqDInLjw==\r\n");
        out.print("Sec-Websocket-Version: 13\r\n\r\n");
        out.flush();

        InputStream in = s.getInputStream();
        String line = readLine(in);
        while (line.length() > 0) {
            System.out.println(line);
            line = readLine(in);
        }

        while (true) {
            int ch = in.read();
            System.out.printf("%tT: %8s / %s\n", new Date(), toBinary(ch), (char) ch);
        }
    }

    private static String readLine(InputStream in) throws IOException {
        StringBuilder builder = new StringBuilder();
        char ch = (char) in.read();
        while (ch != '\n') {
            builder.append(ch);
            ch = (char) in.read();
        }
        return builder.toString().trim();
    }

    private static String toBinary(int value) {
        String s = Integer.toBinaryString(value);
        while (s.length() < 8)
            s = "0" + s;
        return s;
    }

}
