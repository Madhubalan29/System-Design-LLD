package com.example.lld.solid.ocp;

public record Rectangle(double width, double height) implements Shape {
  public Rectangle {
    if (width < 0 || height < 0) {
      throw new IllegalArgumentException("width and height must be non-negative");
    }
  }

  @Override
  public double area() {
    return width * height;
  }
}
