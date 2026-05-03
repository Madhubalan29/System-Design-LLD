package com.example.lld.solid.dip;

import java.util.Objects;

public final class NotificationService {
  private final MessageSender sender;

  public NotificationService(MessageSender sender) {
    this.sender = Objects.requireNonNull(sender, "sender");
  }

  public void notify(String destination, String message) {
    Objects.requireNonNull(destination, "destination");
    Objects.requireNonNull(message, "message");
    sender.send(destination, message);
  }
}
