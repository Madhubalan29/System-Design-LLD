package com.example.lld.components.cache;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class LruCacheTest {

  @Test
  void evictsLeastRecentlyUsedEntry() {
    LruCache<String, String> cache = new LruCache<>(2);

    cache.put("a", "1");
    cache.put("b", "2");

    // Access 'a' so 'b' becomes LRU.
    assertEquals("1", cache.get("a").orElseThrow());

    cache.put("c", "3");

    assertTrue(cache.containsKey("a"));
    assertFalse(cache.containsKey("b"));
    assertTrue(cache.containsKey("c"));
  }

  @Test
  void keysInAccessOrderIsLruToMru() {
    LruCache<String, String> cache = new LruCache<>(3);
    cache.put("a", "1");
    cache.put("b", "2");
    cache.put("c", "3");

    cache.get("a");
    cache.get("b");

    assertEquals(List.of("c", "a", "b"), cache.keysInAccessOrder());
  }
}
