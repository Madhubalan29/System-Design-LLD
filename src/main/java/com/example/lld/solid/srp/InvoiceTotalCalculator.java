package com.example.lld.solid.srp;

import java.util.Objects;

public final class InvoiceTotalCalculator {
  public int totalCents(Invoice invoice) {
    Objects.requireNonNull(invoice, "invoice");
    return invoice.items().stream().mapToInt(InvoiceItem::lineTotalCents).sum();
  }
}
