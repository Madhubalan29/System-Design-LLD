package com.example.lld.patterns.strategy.loadbalancer;

import java.util.List;

public interface LoadBalancingStrategy<T> {
  T choose(List<T> instances);
}
