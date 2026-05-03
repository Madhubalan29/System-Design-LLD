package com.example.lld.solid.dip;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class NotificationServiceTest {

  @Test
  void dependsOnAbstractionNotConcreteSender() {
    CapturingSender sender = new CapturingSender();
    NotificationService service = new NotificationService(sender);

    service.notify("user@example.com", "hello");

    assertEquals(List.of("user@example.com|hello"), sender.sent);
  }

  private static final class CapturingSender implements MessageSender {
    private final List<String> sent = new ArrayList<>();

    @Override
    public void send(String destination, String message) {
      sent.add(destination + "|" + message);
    }
  }
}
