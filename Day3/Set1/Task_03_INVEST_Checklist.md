# Task 03 — INVEST Checklist and Story Refinement

These stories and estimates describe the proposed grocery delivery application for the academic assignment.

### INVEST checklist

| Letter | Quality | Meaning |
| --- | --- | --- |
| I | Independent | Can be developed and tested with minimal dependencies. |
| N | Negotiable | Leaves implementation details open for team discussion. |
| V | Valuable | Delivers value to a user or the business. |
| E | Estimable | Has sufficiently understood scope to estimate relative effort. |
| S | Small | Can reasonably fit within a sprint. |
| T | Testable | Has observable, verifiable outcomes. |

### Initial assessment and final evaluation

PASS indicates a proposed pass; FAIL indicates a refinement problem; PROVISIONAL means a dependency or uncertainty needs validation. This evaluation assumes seeded test data and mock interfaces where appropriate.

| Story | Initial I | Initial N | Initial V | Initial E | Initial S | Initial T | Final assessment |
| --- | --- | --- | --- | --- | --- | --- | --- |
| US01 | PASS | PASS | PASS | PASS | PASS | PASS | Pass |
| US02 | PASS | FAIL | PASS | FAIL | FAIL | FAIL | Pass after refinement |
| US03 | PASS | PASS | PASS | PASS | PASS | PASS | Pass |
| US04 | PASS | PASS | PASS | PASS | PASS | PASS | Pass |
| US05 | PASS | PASS | PASS | PASS | PASS | PASS | Pass |
| US06 | FAIL | PASS | PASS | FAIL | FAIL | PASS | Pass after refinement |
| US07 | PASS | PASS | PASS | PASS | PASS | PASS | Pass |
| US08 | PROVISIONAL | PASS | PASS | PASS | PASS | PASS | Pass subject to order/cart interfaces |
| US09 | PROVISIONAL | PASS | PASS | PASS | PASS | PASS | Pass subject to an order-created event |
| US10 | PROVISIONAL | PASS | PASS | PASS | PASS | PASS | Pass subject to order-status data |
| US11 | PROVISIONAL | PASS | PASS | PASS | PASS | PASS | Pass subject to status events and notification service |
| US12 | PROVISIONAL | PASS | PASS | PROVISIONAL | PROVISIONAL | PASS | Not ready: verify GPS/map interfaces and split if necessary before a future release |

### Rewrite 1 — US02: Search products

**Original story:**

> As a customer, I want an advanced AI search system that finds everything instantly so that I can shop easily.

**Problems:** Negotiable (prescribes AI), Estimable (unclear scope), Small (potentially too large), Testable (undefined "everything instantly").

**Refined story:**

> As a customer, I want to search for products by name so that I can quickly find specific groceries.

**Result:** Search behavior is bounded, measurable and independently testable against a sample product catalogue.

### Rewrite 2 — US06: Update cart

**Original story:**

> As a customer, I want to manage my cart, make payments and request refunds so that I can manage my purchases.

**Problems:** Independent (mixes multiple workflows), Estimable (broad scope), Small (multiple features).

**Refined story:**

> As a customer, I want to change quantities or remove products in my cart so that I can review my intended purchase.

**Result:** The story has one coherent objective. Payment and refund functionality can be planned separately.

See [Task 02 — Epics and User Stories](Task_02_Epics_and_User_Stories.md) for the refined stories.
