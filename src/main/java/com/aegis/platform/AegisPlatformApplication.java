package com.aegis.platform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Aegis Platform — Secure Enterprise Order &amp; Identity Platform.
 *
 * <p>Modular monolith: one Spring Boot application, one PostgreSQL
 * database, one identity provider (Keycloak). Module boundaries are
 * defined in docs/architecture.md and enforced by package structure:
 * inventory (A), orders (B), identity (C), audit (D), platform (E).
 */
@SpringBootApplication
public class AegisPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(AegisPlatformApplication.class, args);
    }
}
