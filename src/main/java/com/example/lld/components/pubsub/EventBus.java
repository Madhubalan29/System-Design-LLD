package com.example.lld.components.pubsub;

import java.util.function.Consumer;

public interface EventBus {
  <E> Subscription subscribe(Class<E> eventType, Consumer<E> handler);

  void publish(Object event);
}
