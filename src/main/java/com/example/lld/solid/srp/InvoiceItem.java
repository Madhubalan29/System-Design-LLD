package com.example.lld.solid.srp;

import java.util.Objects;

public record InvoiceItem(String description, int quantity, int unitPriceCents) {
  public InvoiceItem {
    Objects.requireNonNull(description, "description");
    if (quantity <= 0) {
      throw new IllegalArgumentException("quantity must be positive");
    }
    if (unitPriceCents < 0) {
      throw new IllegalArgumentException("unitPriceCents must be non-negative");
    }
  }

  public int lineTotalCents() {
    return quantity * unitPriceCents;
  }
}
