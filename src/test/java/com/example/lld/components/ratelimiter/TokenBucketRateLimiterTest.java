package com.example.lld.components.ratelimiter;

import static org.junit.jupiter.api.Assertions.*;

import com.example.lld.testkit.MutableClock;
import java.time.Duration;
import java.time.Instant;
import org.junit.jupiter.api.Test;

class TokenBucketRateLimiterTest {

  @Test
  void allowsBurstUpToCapacityThenRefillsOverTime() {
    MutableClock clock = MutableClock.startingAt(Instant.parse("2026-01-01T00:00:00Z"));
    TokenBucketRateLimiter limiter = TokenBucketRateLimiter.create(3, Duration.ofSeconds(3), clock);

    assertTrue(limiter.tryAcquire(1));
    assertTrue(limiter.tryAcquire(1));
    assertTrue(limiter.tryAcquire(1));
    assertFalse(limiter.tryAcquire(1));

    // With refillPeriod=3s and capacity=3, we refill ~1 token / second.
    clock.advance(Duration.ofSeconds(1));
    assertTrue(limiter.tryAcquire(1));
    assertFalse(limiter.tryAcquire(1));

    clock.advance(Duration.ofSeconds(2));
    assertTrue(limiter.tryAcquire(2));
    assertFalse(limiter.tryAcquire(1));
  }

  @Test
  void rejectsRequestsLargerThanCapacity() {
    MutableClock clock = MutableClock.startingAt(Instant.parse("2026-01-01T00:00:00Z"));
    TokenBucketRateLimiter limiter = TokenBucketRateLimiter.create(3, Duration.ofSeconds(3), clock);

    assertFalse(limiter.tryAcquire(4));
  }

  @Test
  void throwsOnNonPositivePermits() {
    MutableClock clock = MutableClock.startingAt(Instant.parse("2026-01-01T00:00:00Z"));
    TokenBucketRateLimiter limiter = TokenBucketRateLimiter.create(3, Duration.ofSeconds(3), clock);

    assertThrows(IllegalArgumentException.class, () -> limiter.tryAcquire(0));
  }
}
