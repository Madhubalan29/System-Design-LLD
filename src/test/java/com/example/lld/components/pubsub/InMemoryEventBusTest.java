package com.example.lld.components.pubsub;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

class InMemoryEventBusTest {

  @Test
  void publishesToSubscribersOfExactEventType() {
    InMemoryEventBus bus = new InMemoryEventBus();
    AtomicInteger counter = new AtomicInteger();

    bus.subscribe(String.class, msg -> counter.incrementAndGet());
    bus.publish("hello");

    assertEquals(1, counter.get());
  }

  @Test
  void unsubscribeStopsReceivingEvents() {
    InMemoryEventBus bus = new InMemoryEventBus();
    AtomicInteger counter = new AtomicInteger();

    Subscription sub = bus.subscribe(String.class, msg -> counter.incrementAndGet());
    bus.publish("one");

    sub.unsubscribe();
    bus.publish("two");

    assertEquals(1, counter.get());
  }
}
