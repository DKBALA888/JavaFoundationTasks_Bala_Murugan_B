# Task 3 — INVEST Review

INVEST: Independent, Negotiable, Valuable, Estimable, Small and Testable. A pass means a story has a coherent user-facing slice and enough detail for estimation, not that implementation is complete. Shared services and data contracts are assumptions; integration dependencies are identified rather than denied. Stories can be developed and tested using agreed fixtures/mocks while related capabilities are delivered.

## Initial review

| Story | I | N | V | E | S | T | Finding / action |
|---|---|---|---|---|---|---|---|
| US01 | Pass | Pass | Pass | Pass | Pass | Pass | Clear searchable filters; test matching and no-results. |
| US02 | Pass | Pass | Pass | Pass | Pass | Pass | Slot read can use seeded published availability. |
| US03 | Fail | Pass | Pass | Fail | Fail | Fail | Original bundled search, slots, booking and reminders; split into US01, US02, US03, US08. |
| US04 | Pass | Pass | Pass | Pass | Pass | Pass | Read-only patient-owned appointment view; use fixture bookings. |
| US05 | Pass | Pass | Pass | Pass | Pass | Pass | Atomic move with original retained on failure; seed slots and booking. |
| US06 | Pass | Pass | Pass | Pass | Pass | Fail | Original was vague about eligibility and successful cancellation. |
| US07 | Pass | Pass | Pass | Pass | Pass | Pass | Separate preference management, independent of sending. |
| US08 | Pass | Pass | Pass | Pass | Pass | Pass | Stub the supported notification provider; measurable queue behavior. |
| US09 | Pass | Pass | Pass | Pass | Pass | Pass | Use a test change event; no dependency on actual channel delivery. |
| US10 | Pass | Pass | Pass | Pass | Pass | Pass | Read-only authorized schedule; test with seeded doctor calendar. |
| US11 | Pass | Pass | Pass | Pass | Pass | Pass | Single publish action; test overlaps and access control. |
| US12 | Pass | Pass | Pass | Pass | Pass | Pass | Block unbooked slot only; preserve booked slots. |

## Rewrites

### US03 — independent vertical slice

**Before:** As a patient, I want to find a doctor, view schedules, book an appointment and get reminders so that I can get medical care.

**Failure:** Multiple distinct user goals are bundled; effort is difficult to estimate; the story cannot be tested as one small behavior. Search, slot browsing and reminder delivery are now separate stories (US01, US02 and US08).

**After:** As a patient, I want to confirm a selected available doctor appointment slot so that I can reserve a consultation and receive a booking reference.

**Testability:** a current available slot produces one appointment and reference; a stale taken slot is rejected without a duplicate booking. Independent testing uses a selected seeded slot.

### US06 — testable cancellation

**Before:** As a patient, I want the app to cancel appointments properly so that everything works.

**Failure:** No measurable outcome, eligibility rule or expected failure behavior is specified.

**After:** As a patient, I want to cancel an eligible appointment that I own so that I can free the appointment slot if I cannot attend.

**Testability:** eligible owned confirmed appointment becomes Cancelled and its slot is released exactly once; ineligible or unauthorized requests make no change; repeated cancellation does not release additional capacity.

## Final INVEST review

| Story | I | N | V | E | S | T |
|---|---|---|---|---|---|---|
| US01 | Pass | Pass | Pass | Pass | Pass | Pass |
| US02 | Pass | Pass | Pass | Pass | Pass | Pass |
| US03 | Pass | Pass | Pass | Pass | Pass | Pass |
| US04 | Pass | Pass | Pass | Pass | Pass | Pass |
| US05 | Pass | Pass | Pass | Pass | Pass | Pass |
| US06 | Pass | Pass | Pass | Pass | Pass | Pass |
| US07 | Pass | Pass | Pass | Pass | Pass | Pass |
| US08 | Pass | Pass | Pass | Pass | Pass | Pass |
| US09 | Pass | Pass | Pass | Pass | Pass | Pass |
| US10 | Pass | Pass | Pass | Pass | Pass | Pass |
| US11 | Pass | Pass | Pass | Pass | Pass | Pass |
| US12 | Pass | Pass | Pass | Pass | Pass | Pass |

All 12 final stories are proposed ready for refinement under the stated assumptions. Technical integration and policy choices still need team agreement; the pass does not imply real tests were executed.
