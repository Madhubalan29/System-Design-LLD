package com.example.lld.components.cache;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class LruCache<K, V> implements Cache<K, V> {
  private final int maxSize;
  private final LinkedHashMap<K, V> map;

  public LruCache(int maxSize) {
    if (maxSize <= 0) {
      throw new IllegalArgumentException("maxSize must be positive");
    }
    this.maxSize = maxSize;
    this.map =
        new LinkedHashMap<>(16, 0.75f, true) {
          @Override
          protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > LruCache.this.maxSize;
          }
        };
  }

  @Override
  public synchronized Optional<V> get(K key) {
    Objects.requireNonNull(key, "key");
    return Optional.ofNullable(map.get(key));
  }

  @Override
  public synchronized void put(K key, V value) {
    Objects.requireNonNull(key, "key");
    Objects.requireNonNull(value, "value");
    map.put(key, value);
  }

  @Override
  public synchronized Optional<V> remove(K key) {
    Objects.requireNonNull(key, "key");
    return Optional.ofNullable(map.remove(key));
  }

  @Override
  public synchronized boolean containsKey(K key) {
    Objects.requireNonNull(key, "key");
    return map.containsKey(key);
  }

  @Override
  public synchronized int size() {
    return map.size();
  }

  @Override
  public synchronized void clear() {
    map.clear();
  }

  /**
   * Snapshot of current entries. Intended for debugging / learning (not for production use).
   */
  public synchronized Map<K, V> snapshot() {
    return Map.copyOf(map);
  }

  /**
   * Keys ordered from least-recently-used (LRU) to most-recently-used (MRU).
   */
  public synchronized List<K> keysInAccessOrder() {
    return List.copyOf(map.keySet());
  }
}
