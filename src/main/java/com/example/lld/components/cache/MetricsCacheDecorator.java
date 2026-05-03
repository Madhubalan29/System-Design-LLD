package com.example.lld.components.cache;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public final class MetricsCacheDecorator<K, V> implements Cache<K, V> {
  private final Cache<K, V> delegate;
  private final AtomicLong hits = new AtomicLong();
  private final AtomicLong misses = new AtomicLong();

  public MetricsCacheDecorator(Cache<K, V> delegate) {
    this.delegate = Objects.requireNonNull(delegate, "delegate");
  }

  @Override
  public Optional<V> get(K key) {
    Optional<V> value = delegate.get(key);
    if (value.isPresent()) {
      hits.incrementAndGet();
    } else {
      misses.incrementAndGet();
    }
    return value;
  }

  @Override
  public void put(K key, V value) {
    delegate.put(key, value);
  }

  @Override
  public Optional<V> remove(K key) {
    return delegate.remove(key);
  }

  @Override
  public boolean containsKey(K key) {
    return delegate.containsKey(key);
  }

  @Override
  public int size() {
    return delegate.size();
  }

  @Override
  public void clear() {
    delegate.clear();
  }

  public CacheMetrics metricsSnapshot() {
    return new CacheMetrics(hits.get(), misses.get());
  }
}
