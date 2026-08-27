package ch.fhnw.ds.akka.chat;

import java.io.Serializable;

public record LoginMessage(String username) implements Serializable {
}
