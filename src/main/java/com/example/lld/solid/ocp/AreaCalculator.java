package com.example.lld.solid.ocp;

import java.util.List;
import java.util.Objects;

public final class AreaCalculator {
  public double totalArea(List<? extends Shape> shapes) {
    Objects.requireNonNull(shapes, "shapes");
    return shapes.stream().mapToDouble(Shape::area).sum();
  }
}
