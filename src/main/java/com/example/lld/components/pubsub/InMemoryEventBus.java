package com.example.lld.components.pubsub;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

/**
 * A tiny in-memory pub-sub (Observer pattern).
 *
 * <p>For simplicity this publishes only to subscribers of the event's exact class.
 */
public final class InMemoryEventBus implements EventBus {
  private final ConcurrentHashMap<Class<?>, CopyOnWriteArrayList<Consumer<?>>> subscribers =
      new ConcurrentHashMap<>();

  @Override
  public <E> Subscription subscribe(Class<E> eventType, Consumer<E> handler) {
    Objects.requireNonNull(eventType, "eventType");
    Objects.requireNonNull(handler, "handler");

    CopyOnWriteArrayList<Consumer<?>> list =
        subscribers.computeIfAbsent(eventType, ignored -> new CopyOnWriteArrayList<>());
    list.add(handler);

    return () -> list.remove(handler);
  }

  @Override
  public void publish(Object event) {
    Objects.requireNonNull(event, "event");

    CopyOnWriteArrayList<Consumer<?>> list = subscribers.get(event.getClass());
    if (list == null) {
      return;
    }

    for (Consumer<?> rawHandler : list) {
      @SuppressWarnings("unchecked")
      Consumer<Object> handler = (Consumer<Object>) rawHandler;
      handler.accept(event);
    }
  }
}
