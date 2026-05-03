package com.example.lld;

import com.example.lld.components.cache.LruCache;
import com.example.lld.components.cache.MetricsCacheDecorator;
import com.example.lld.components.pubsub.InMemoryEventBus;
import com.example.lld.components.ratelimiter.TokenBucketRateLimiter;
import com.example.lld.patterns.strategy.loadbalancer.LoadBalancer;
import com.example.lld.patterns.strategy.loadbalancer.RoundRobinStrategy;

import java.time.Clock;
import java.time.Duration;
import java.util.List;

public final class App {
  public static void main(String[] args) {
    var rawCache = new LruCache<String, String>(2);
    var cache = new MetricsCacheDecorator<>(rawCache);

    cache.put("a", "1");
    cache.put("b", "2");
    cache.get("a"); // hit
    cache.get("missing"); // miss
    cache.put("c", "3"); // evicts "b" (LRU)

    System.out.println("Cache snapshot: " + rawCache.snapshot());
    System.out.println("Cache metrics: " + cache.metricsSnapshot());

    var limiter = TokenBucketRateLimiter.create(3, Duration.ofSeconds(1), Clock.systemUTC());
    System.out.println("Rate limiter:");
    for (int i = 1; i <= 5; i++) {
      System.out.println("  tryAcquire(1) #" + i + " -> " + limiter.tryAcquire(1));
    }

    var bus = new InMemoryEventBus();
    bus.subscribe(String.class, msg -> System.out.println("Event received: " + msg));
    bus.publish("hello pub-sub");

    var lb =
        new LoadBalancer<>(
            List.of("instance-1", "instance-2", "instance-3"), new RoundRobinStrategy<>());
    System.out.println("Load balancer:");
    for (int i = 1; i <= 5; i++) {
      System.out.println("  next -> " + lb.next());
    }
  }
}
