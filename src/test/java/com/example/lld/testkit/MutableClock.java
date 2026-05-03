package com.example.lld.testkit;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Objects;

public final class MutableClock extends Clock {
  private Instant instant;
  private final ZoneId zone;

  public MutableClock(Instant initialInstant, ZoneId zone) {
    this.instant = Objects.requireNonNull(initialInstant, "initialInstant");
    this.zone = Objects.requireNonNull(zone, "zone");
  }

  public static MutableClock startingAt(Instant initialInstant) {
    return new MutableClock(initialInstant, ZoneId.of("UTC"));
  }

  @Override
  public ZoneId getZone() {
    return zone;
  }

  @Override
  public Clock withZone(ZoneId zone) {
    return new MutableClock(instant, zone);
  }

  @Override
  public Instant instant() {
    return instant;
  }

  public void advance(Duration duration) {
    Objects.requireNonNull(duration, "duration");
    instant = instant.plus(duration);
  }
}
