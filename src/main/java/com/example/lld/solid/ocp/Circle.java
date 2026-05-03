package com.example.lld.solid.ocp;

public record Circle(double radius) implements Shape {
  public Circle {
    if (radius < 0) {
      throw new IllegalArgumentException("radius must be non-negative");
    }
  }

  @Override
  public double area() {
    return Math.PI * radius * radius;
  }
}
