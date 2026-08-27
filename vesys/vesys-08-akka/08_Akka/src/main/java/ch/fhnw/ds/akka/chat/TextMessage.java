package ch.fhnw.ds.akka.chat;

import java.io.Serializable;

public record TextMessage(String username, String message) implements Serializable {
}
