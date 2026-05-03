package com.example.lld.components.ratelimiter;

import java.time.Clock;
import java.time.Duration;
import java.util.Objects;

/**
 * Token Bucket rate limiter.
 *
 * <p>- {@code capacity}: max burst size
 * <p>- {@code refillPeriod}: time to refill from 0 -> capacity at a steady rate
 */
public final class TokenBucketRateLimiter implements RateLimiter {
  private final int capacity;
  private final double refillTokensPerMillis;
  private final Clock clock;

  private double availableTokens;
  private long lastRefillTimeMillis;

  public static TokenBucketRateLimiter create(int capacity, Duration refillPeriod, Clock clock) {
    return new TokenBucketRateLimiter(capacity, refillPeriod, clock);
  }

  public TokenBucketRateLimiter(int capacity, Duration refillPeriod, Clock clock) {
    if (capacity <= 0) {
      throw new IllegalArgumentException("capacity must be positive");
    }
    Objects.requireNonNull(refillPeriod, "refillPeriod");
    if (refillPeriod.isZero() || refillPeriod.isNegative()) {
      throw new IllegalArgumentException("refillPeriod must be positive");
    }
    this.clock = Objects.requireNonNull(clock, "clock");

    this.capacity = capacity;

    long refillMillis = Math.max(1, refillPeriod.toMillis());
    this.refillTokensPerMillis = (double) capacity / (double) refillMillis;

    this.availableTokens = capacity;
    this.lastRefillTimeMillis = clock.millis();
  }

  @Override
  public synchronized boolean tryAcquire(int permits) {
    if (permits <= 0) {
      throw new IllegalArgumentException("permits must be positive");
    }
    if (permits > capacity) {
      return false;
    }

    refill();
    if (availableTokens >= permits) {
      availableTokens -= permits;
      return true;
    }
    return false;
  }

  private void refill() {
    long nowMillis = clock.millis();
    long elapsedMillis = nowMillis - lastRefillTimeMillis;
    if (elapsedMillis <= 0) {
      return;
    }

    double tokensToAdd = elapsedMillis * refillTokensPerMillis;
    if (tokensToAdd <= 0d) {
      return;
    }

    availableTokens = Math.min(capacity, availableTokens + tokensToAdd);
    lastRefillTimeMillis = nowMillis;
  }

  /**
   * Exposed for learning/testing.
   */
  public synchronized double availableTokens() {
    refill();
    return availableTokens;
  }

  public int capacity() {
    return capacity;
  }
}
