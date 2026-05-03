package com.example.lld.patterns.creational.builder;

import static org.junit.jupiter.api.Assertions.*;

import java.net.URI;
import java.time.Duration;
import org.junit.jupiter.api.Test;

class HttpRequestTest {

  @Test
  void buildsImmutableRequest() {
    HttpRequest req =
        HttpRequest.builder("get", URI.create("https://example.com"))
            .header("Accept", "application/json")
            .timeout(Duration.ofSeconds(2))
            .body("{\"ok\":true}")
            .build();

    assertEquals("GET", req.method());
    assertEquals(URI.create("https://example.com"), req.uri());
    assertEquals("application/json", req.headers().get("Accept"));
    assertEquals(Duration.ofSeconds(2), req.timeout());
    assertEquals("{\"ok\":true}", req.body().orElseThrow());

    assertThrows(UnsupportedOperationException.class, () -> req.headers().put("X", "y"));
  }
}
