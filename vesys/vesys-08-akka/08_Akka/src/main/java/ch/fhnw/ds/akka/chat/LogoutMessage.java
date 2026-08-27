package ch.fhnw.ds.akka.chat;

import java.io.Serializable;

public record LogoutMessage(String username) implements Serializable {
}
