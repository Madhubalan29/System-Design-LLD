package com.example.lld.components.cache;

import java.util.Optional;

public interface Cache<K, V> {
  Optional<V> get(K key);

  void put(K key, V value);

  Optional<V> remove(K key);

  boolean containsKey(K key);

  int size();

  void clear();
}
