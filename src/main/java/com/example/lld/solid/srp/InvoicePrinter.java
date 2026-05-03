package com.example.lld.solid.srp;

import java.util.Objects;

public final class InvoicePrinter {
  public String print(Invoice invoice, int totalCents) {
    Objects.requireNonNull(invoice, "invoice");
    return "Invoice{id='%s', items=%d, totalCents=%d}"
        .formatted(invoice.id(), invoice.items().size(), totalCents);
  }
  
}
