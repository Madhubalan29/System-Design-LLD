package com.example.lld.patterns.strategy.loadbalancer;

import java.util.List;
import java.util.Objects;
import java.util.Random;

public final class RandomStrategy<T> implements LoadBalancingStrategy<T> {
  private final Random random;

  public RandomStrategy() {
    this(new Random());
  }

  public RandomStrategy(Random random) {
    this.random = Objects.requireNonNull(random, "random");
  }

  @Override
  public T choose(List<T> instances) {
    Objects.requireNonNull(instances, "instances");
    if (instances.isEmpty()) {
      throw new IllegalArgumentException("instances must not be empty");
    }

    return instances.get(random.nextInt(instances.size()));
  }
}
