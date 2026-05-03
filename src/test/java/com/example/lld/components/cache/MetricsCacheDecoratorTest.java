package com.example.lld.components.cache;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MetricsCacheDecoratorTest {

  @Test
  void countsHitsAndMisses() {
    MetricsCacheDecorator<String, String> cache = new MetricsCacheDecorator<>(new LruCache<>(10));

    cache.put("a", "1");
    assertEquals("1", cache.get("a").orElseThrow());
    assertTrue(cache.get("missing").isEmpty());

    CacheMetrics metrics = cache.metricsSnapshot();
    assertEquals(1, metrics.hits());
    assertEquals(1, metrics.misses());
  }
}
