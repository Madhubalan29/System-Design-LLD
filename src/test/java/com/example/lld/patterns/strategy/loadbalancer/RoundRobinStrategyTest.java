package com.example.lld.patterns.strategy.loadbalancer;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class RoundRobinStrategyTest {

  @Test
  void cyclesThroughInstances() {
    LoadBalancer<String> lb =
        new LoadBalancer<>(List.of("a", "b", "c"), new RoundRobinStrategy<>());

    assertEquals("a", lb.next());
    assertEquals("b", lb.next());
    assertEquals("c", lb.next());
    assertEquals("a", lb.next());
  }
}
