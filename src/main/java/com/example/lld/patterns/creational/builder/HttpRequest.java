package com.example.lld.patterns.creational.builder;

import java.net.URI;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class HttpRequest {
  private final String method;
  private final URI uri;
  private final Map<String, String> headers;
  private final Optional<String> body;
  private final Duration timeout;

  private HttpRequest(Builder builder) {
    this.method = builder.method;
    this.uri = builder.uri;
    this.headers = Collections.unmodifiableMap(new LinkedHashMap<>(builder.headers));
    this.body = Optional.ofNullable(builder.body);
    this.timeout = builder.timeout;
  }

  public String method() {
    return method;
  }

  public URI uri() {
    return uri;
  }

  public Map<String, String> headers() {
    return headers;
  }

  public Optional<String> body() {
    return body;
  }

  public Duration timeout() {
    return timeout;
  }

  public static Builder builder(String method, URI uri) {
    return new Builder(method, uri);
  }

  public static final class Builder {
    private final String method;
    private final URI uri;
    private final Map<String, String> headers = new LinkedHashMap<>();

    private String body;
    private Duration timeout = Duration.ofSeconds(5);

    private Builder(String method, URI uri) {
      this.method = Objects.requireNonNull(method, "method").toUpperCase();
      this.uri = Objects.requireNonNull(uri, "uri");
    }

    public Builder header(String name, String value) {
      headers.put(Objects.requireNonNull(name, "name"), Objects.requireNonNull(value, "value"));
      return this;
    }

    public Builder timeout(Duration timeout) {
      this.timeout = Objects.requireNonNull(timeout, "timeout");
      return this;
    }

    public Builder body(String body) {
      this.body = Objects.requireNonNull(body, "body");
      return this;
    }

    public HttpRequest build() {
      return new HttpRequest(this);
    }
  }
}
