package com.example.lld.components.ratelimiter;

public interface RateLimiter {
  boolean tryAcquire(int permits);
}
