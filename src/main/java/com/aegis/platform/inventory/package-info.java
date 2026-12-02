/**
 * Module A — Inventory.
 *
 * <p>Owns products, categories, warehouses, stock levels and stock
 * adjustments. Depends on the platform module for configuration only.
 * Other modules reach inventory exclusively through its public service
 * interface — never its tables, repositories or internal classes.
 *
 * <p>Stock integrity under concurrency is enforced in the database
 * (constraints + atomic updates), not by application-level hope.
 *
 * <p>Boundary rules: see docs/architecture.md.
 */
package com.aegis.platform.inventory;
