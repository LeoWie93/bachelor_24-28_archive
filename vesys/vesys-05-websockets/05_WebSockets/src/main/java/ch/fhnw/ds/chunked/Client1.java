package ch.fhnw.ds.chunked;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.stream.Stream;

public class Client1 {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI("http://localhost:8080/chunked"))
                .GET()
                .build();

        HttpResponse<Stream<String>> response = client.send(request, HttpResponse.BodyHandlers.ofLines());

        System.out.println("Statuscode: " + response.statusCode());
        System.out.println("Headers:");
        response.headers().map().forEach((k, v) -> System.out.println(k + ": " + v));
        System.out.println("Body:");
        response.body().forEach(line -> System.out.println(line));
    }
}
