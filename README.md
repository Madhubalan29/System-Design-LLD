# Java Low-Level Design (LLD) System Design Concepts

A Java-first playground for **Low Level Design** concepts you’ll use in system design interviews and real-world backend codebases.

## What’s inside

- **SOLID principles** (clean boundaries, extensibility)
- **Design patterns** (creational / structural / behavioral)
- **Reusable system components** (cache, rate limiter, pub-sub, load balancing)

The goal is practical, runnable code with tests — each concept is small, focused, and easy to extend.

## Prerequisites

- Java (this repo targets **Java 17** via Maven compiler `release`)
- Maven 3.x

## Run

- Run all tests: `mvn test`
- Run the demo app: `mvn -q -DskipTests package && java -cp target/java-lld-system-design-0.1.0-SNAPSHOT.jar com.example.lld.App`

## Package map

- `com.example.lld.solid.*` — SOLID examples
- `com.example.lld.patterns.*` — design patterns
- `com.example.lld.components.*` — system building blocks

## Suggested way to add more

Add a new package under `src/main/java/com/example/lld/` and a matching `*Test` under `src/test/java/...`.

If you want, tell me which LLD case studies you want next (e.g., Parking Lot, Elevator, Splitwise, Vending Machine) and I’ll scaffold them in the same style.
