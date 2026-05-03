package com.example.lld.solid.ocp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class AreaCalculatorTest {

  @Test
  void totalsAreasUsingPolymorphism() {
    AreaCalculator calc = new AreaCalculator();

    double total = calc.totalArea(List.of(new Rectangle(2, 3), new Circle(1)));

    assertEquals(6 + Math.PI, total, 1e-9);
  }
}
