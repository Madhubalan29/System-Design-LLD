package com.example.lld.solid.srp;

import java.util.List;
import java.util.Objects;

public record Invoice(String id, List<InvoiceItem> items) {
  public Invoice {
    Objects.requireNonNull(id, "id");
    Objects.requireNonNull(items, "items");
  }
}
