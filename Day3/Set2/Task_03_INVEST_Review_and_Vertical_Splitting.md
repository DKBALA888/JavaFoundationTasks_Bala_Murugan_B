# Task 03 — INVEST Review and Vertical Splitting

## INVEST criteria

| Criterion | Meaning |
| --- | --- |
| I — Independent | Minimal coupling; can deliver or test the user outcome independently with appropriate fixtures. |
| N — Negotiable | Does not dictate unnecessary implementation details. |
| V — Valuable | Delivers a meaningful user or business outcome. |
| E — Estimable | Scope and uncertainty are understood sufficiently for estimation. |
| S — Small | Can reasonably fit into a sprint, subject to team capacity. |
| T — Testable | Observable behavior can be validated. |

## Initial oversized stories and their refinement

### Oversized story A: register every claim type

**Before:** As a policyholder, I want to submit every type of insurance claim in one universal portal so that I can register any claim.

**Initial INVEST:** I: uncertain; N: pass; V: pass; E: fail; S: fail; T: uncertain. The scope includes unknown claim types and validation rules.

**Vertical split (by business scenario):**

- US01 — Register a motor claim: complete a motor claim from form to validation, persistence and confirmation.
- US02 — Register a home claim: complete a home claim from form to validation, persistence and confirmation.

Both slices include the relevant interface, business rules, storage and testing. They are not separate front-end, back-end or database tasks. Other claim types can be refined for future releases.

### Oversized story B: send every settlement update

**Before:** As a policyholder, I want all possible settlement updates through every communication channel so that I always know what is happening.

**Initial INVEST:** I: uncertain; N: pass; V: pass; E: fail; S: fail; T: fail because "all possible updates" is undefined.

**Vertical split (by user-visible business event):**

- US11 — Receive settlement approval update in the portal, from approval event to customer-visible message.
- US12 — Receive settlement payment update in the portal, from payment event to customer-visible message.

These are end-to-end slices with triggering event, message handling, customer display and testing. Additional channels and events remain outside this release.

The initial backlog contained 11 stories (two oversized originals and nine other stories). Replacing each oversized original with two smaller end-to-end stories yields **13 final stories**.

## Final INVEST assessment

P = proposed pass; C = conditional on validating the stated dependency. A conditional story must be refined before sprint selection. The estimates are illustrative.

| Story | I | N | V | E | S | T | Rationale |
| --- | --- | --- | --- | --- | --- | --- | --- |
| US01 | C | P | P | P | P | P | Motor submission independently testable with seeded eligible policies; confirm policy interface. |
| US02 | C | P | P | P | P | P | Home submission independently testable with home policy fixtures. |
| US03 | P | P | P | P | P | P | Draft save has a clear persistence outcome. |
| US04 | C | P | P | P | P | P | Draft resume testable with pre-existing draft data. |
| US05 | C | P | P | P | P | P | One image evidence flow, with existing claim and upload service fixtures. |
| US06 | C | P | P | C | P | P | PDF validation and scanning service assumptions must be confirmed. |
| US07 | C | P | P | P | P | P | Pending attachment removal can be tested with seeded attachment data. |
| US08 | C | P | P | P | P | P | Latest status displayed from known claim data. |
| US09 | C | P | P | P | P | P | History can be tested with seeded dated status events. |
| US10 | C | P | P | P | P | P | Outstanding document requests require a known interface. |
| US11 | C | P | P | P | P | P | One approval event and a visible in-portal notification. |
| US12 | C | P | P | P | P | P | One payment-recorded event and corresponding notification. |
| US13 | C | P | P | P | P | P | Read-state operation testable with existing notification fixtures. |

For all conditional independence assessments, use agreed interfaces and realistic test fixtures so each end-to-end slice can be tested without waiting for every related user story. Reassess "Small" at refinement when actual sprint capacity is known.

See [Task 02](Task_02_Epics_and_User_Stories.md) for the final story wording.
