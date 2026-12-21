# Task 5 — Business Value versus Effort and Planning Poker

## Prioritisation method

Business value is a proposed relative score from 1 (low) to 10 (high), based on patient usefulness, hospital operational benefit and the importance of the booking flow. Effort is the team's proposed Fibonacci story-point estimate. Value-to-effort score = business value / story points. Rank descending score; ties favour higher business value, then story ID. This is a lightweight ordering heuristic, not a guarantee of release sequence. The Product Owner may move a prerequisite earlier for an end-to-end increment: e.g., publish minimal availability (US11), view it (US02), and book it (US03). For testing, seeded data allows smaller vertical slices to be developed independently.

| Rank | Story | Epic | Business value | Story points | Value / effort |
|---:|---|---|---:|---:|---:|
| 1 | US02 — View available appointment slots | Booking | 10 | 3 | 3.33 |
| 2 | US06 — Cancel an appointment | Rescheduling and Cancellation | 10 | 3 | 3.33 |
| 3 | US04 — View upcoming appointments | Rescheduling and Cancellation | 6 | 2 | 3.00 |
| 4 | US01 — Find doctors by specialty | Booking | 8 | 3 | 2.67 |
| 5 | US08 — Receive appointment reminder | Reminders | 8 | 3 | 2.67 |
| 6 | US12 — Block a vacant appointment slot | Doctor Schedule Management | 8 | 3 | 2.67 |
| 7 | US07 — Set reminder preferences | Reminders | 5 | 2 | 2.50 |
| 8 | US09 — Receive appointment-change notification | Reminders | 7 | 3 | 2.33 |
| 9 | US03 — Book a selected appointment | Booking | 10 | 5 | 2.00 |
| 10 | US10 — View doctor schedule | Doctor Schedule Management | 6 | 3 | 2.00 |
| 11 | US05 — Reschedule an appointment | Rescheduling and Cancellation | 9 | 5 | 1.80 |
| 12 | US11 — Publish appointment availability | Doctor Schedule Management | 9 | 5 | 1.80 |

**Total backlog size: 40 story points across 12 stories.** Epics and documentation tasks are not included. This is a ranked product backlog, not a commitment to deliver 40 points in one Sprint.

## Simulated Planning Poker round

The following is an illustrative classroom simulation, not a claim that actual team members voted. Three hypothetical developers (mobile, backend and QA) independently reveal cards from 1, 2, 3, 5, 8, 13 after the Product Owner clarifies each story. Discuss highest and lowest values, then re-vote until a single consensus estimate is agreed. Scrum Master facilitates rather than imposing an estimate.

Reference US02 = 3 points. It is a small end-to-end read flow requiring UI, data retrieval and validation of available slots; it has moderate, understood complexity without creating or changing appointment state.

| Story | Mobile | Backend | QA | Consensus |
|---|---:|---:|---:|---:|
| US01 | 3 | 3 | 5 | 3 |
| US02 | 3 | 3 | 3 | 3 |
| US03 | 5 | 8 | 5 | 5 |
| US04 | 2 | 2 | 3 | 2 |
| US05 | 5 | 8 | 5 | 5 |
| US06 | 3 | 3 | 3 | 3 |
| US07 | 2 | 3 | 2 | 2 |
| US08 | 3 | 5 | 3 | 3 |
| US09 | 3 | 3 | 5 | 3 |
| US10 | 3 | 3 | 2 | 3 |
| US11 | 5 | 8 | 5 | 5 |
| US12 | 3 | 3 | 3 | 3 |

### Example discussions and re-votes
- US03: 5 / 8 / 5. Backend anticipated simultaneous booking conflicts. The team agreed a transactional slot reservation and uniqueness/integration tests are included, while notifications are separate. Proposed re-vote 5 / 5 / 5.
- US05: 5 / 8 / 5. Atomic slot swap and preservation of the original booking on failure were clarified; payment changes are not in scope. Proposed re-vote 5 / 5 / 5.
- US11: 5 / 8 / 5. Clarified that the story is limited to publishing non-overlapping future slots, not recurring schedules or complex import. Proposed re-vote 5 / 5 / 5.
- For smaller spreads, participants clarified boundaries and agreed the listed consensus. No averaging of cards.

## Story point versus an hour

A story point measures relative size (complexity, effort, uncertainty and risk), not duration. An hour measures actual elapsed effort or time. For example, a 5-point story is relatively larger/riskier than a 3-point story, but neither has a fixed hours conversion. The team learns capacity from its actual completed increments over time. Do not invent velocity before the first Sprint.
