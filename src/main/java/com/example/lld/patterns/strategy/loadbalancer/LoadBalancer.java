package com.example.lld.patterns.strategy.loadbalancer;

import java.util.List;
import java.util.Objects;

public final class LoadBalancer<T> {
  private final List<T> instances;
  private final LoadBalancingStrategy<T> strategy;

  public LoadBalancer(List<T> instances, LoadBalancingStrategy<T> strategy) {
    Objects.requireNonNull(instances, "instances");
    if (instances.isEmpty()) {
      throw new IllegalArgumentException("instances must not be empty");
    }
    this.instances = List.copyOf(instances);
    this.strategy = Objects.requireNonNull(strategy, "strategy");
  }

  public T next() {
    return strategy.choose(instances);
  }

  public List<T> instances() {
    return instances;
  }
}
