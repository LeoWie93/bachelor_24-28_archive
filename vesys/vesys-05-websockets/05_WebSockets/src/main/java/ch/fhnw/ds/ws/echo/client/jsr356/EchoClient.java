package ch.fhnw.ds.ws.echo.client.jsr356;

import java.io.IOException;
import java.net.URI;
import java.util.concurrent.CountDownLatch;

import org.glassfish.tyrus.client.ClientManager;

import jakarta.websocket.ClientEndpoint;
import jakarta.websocket.CloseReason;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;

@ClientEndpoint
public class EchoClient {

    private static CountDownLatch latch = new CountDownLatch(1);

    @OnOpen
    public void onOpen(Session session) throws IOException {
        System.out.println("onOpen " + Thread.currentThread());
        session.getBasicRemote().sendText("Hello");
//      session.getBasicRemote().sendBinary(ByteBuffer.wrap(new byte[]{'h', 'e', 'l', 'o'})); // sends a binary message

//      session.getBasicRemote().sendText("Hello", false);
//      session.getBasicRemote().sendText("World", true);
        
//        // Sending a String with a DataOutputStream
//        ByteArrayOutputStream bos = new ByteArrayOutputStream();
//        DataOutputStream dos = new DataOutputStream(bos);
//        dos.writeUTF("Hello");
//        session.getBasicRemote().sendBinary(ByteBuffer.wrap(bos.toByteArray()));
    }

    @OnMessage
    public void onMessage(Session session, String message) throws IOException {
        System.out.println("onMessage " + message + " " + Thread.currentThread());
        session.close();
    }

    @OnClose
    public void onClose(Session session, CloseReason closeReason) {
        System.out.printf("[%s] Session %s closed because of %s\n", Thread.currentThread(), session.getId(),
                closeReason);
        latch.countDown();
    }

    @OnError
    public void onError(Throwable exception, Session session) {
        System.out.println("an error occured on connection " + session.getId() + ":" + exception);
    }

    public static void main(String[] args) throws Exception {
        // URI url = new URI("ws://86.119.38.130:8080/websockets/echo");
        URI url = new URI("ws://localhost:2222/websockets/echo");

        // System.out.println(Thread.currentThread());
        ClientManager client = ClientManager.createClient();
        client.connectToServer(EchoClient.class, url);
        latch.await();
    }

}
