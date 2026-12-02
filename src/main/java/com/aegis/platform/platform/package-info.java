/**
 * Module E — Platform.
 *
 * <p>Domain-free shared plumbing only: security configuration, error
 * handling, observability and shared types. Nothing domain-specific
 * lives here. "Used by two modules" is not enough for a type to belong
 * in this package — it must also mean the same thing in both.
 *
 * <p>Boundary rules: see docs/architecture.md.
 */
package com.aegis.platform.platform;
