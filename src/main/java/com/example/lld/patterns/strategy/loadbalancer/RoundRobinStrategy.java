package com.example.lld.patterns.strategy.loadbalancer;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public final class RoundRobinStrategy<T> implements LoadBalancingStrategy<T> {
  private final AtomicInteger counter = new AtomicInteger(0);

  @Override
  public T choose(List<T> instances) {
    Objects.requireNonNull(instances, "instances");
    if (instances.isEmpty()) {
      throw new IllegalArgumentException("instances must not be empty");
    }

    int index = Math.floorMod(counter.getAndIncrement(), instances.size());
    return instances.get(index);
  }
}
