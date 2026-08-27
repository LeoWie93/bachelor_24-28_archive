package ch.fhnw.ds.chunked;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

public class Server1 {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/chunked", new ChunkedHandler());
        server.start();
        System.out.println("server started on " + server.getAddress());
    }

    static class ChunkedHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Content-type", "text/plain");
            exchange.sendResponseHeaders(200, 0); // chunked
            try (OutputStream os = exchange.getResponseBody()) {
                int i = 0;
                while (true) {
                    String line = "" + i++ + "\n";
                    os.write(line.getBytes(Charset.forName("UTF-8")));
                    os.flush();
                    try { Thread.sleep(1000); } catch (InterruptedException e) { }
                }
            }
        }
    }
}
