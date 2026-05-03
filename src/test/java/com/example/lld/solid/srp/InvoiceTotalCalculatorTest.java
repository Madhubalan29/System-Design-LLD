package com.example.lld.solid.srp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class InvoiceTotalCalculatorTest {

  @Test
  void sumsLineTotals() {
    Invoice invoice =
        new Invoice(
            "inv-1",
            List.of(new InvoiceItem("pen", 2, 50), new InvoiceItem("notebook", 1, 200)));

    InvoiceTotalCalculator calc = new InvoiceTotalCalculator();

    assertEquals(300, calc.totalCents(invoice));
  }
}
