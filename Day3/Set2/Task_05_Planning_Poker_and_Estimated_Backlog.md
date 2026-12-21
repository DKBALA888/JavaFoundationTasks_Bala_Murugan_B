# Task 05 — Planning Poker and Estimated Backlog

## Estimation approach

Use Planning Poker cards **1, 2, 3, 5, 8, 13**. Developers discuss the story, choose an individual estimate privately, reveal their cards together, discuss the greatest differences, and re-vote to agree a point value or request additional refinement. Story points represent relative complexity, effort and uncertainty, not hours.

Reference story: US08 — View current claim status (3 points). It has a bounded customer-facing outcome and a known data dependency, so other stories can be compared against it.

**Important:** This is an illustrative academic voting record and provisional backlog, not evidence of an actual team meeting. Validate assumptions and replace the sample votes with real team votes if required by the course.

## Illustrative Planning Poker record

| Story | Dev A | Dev B | Dev C | Dev D | Proposed consensus |
| --- | ---: | ---: | ---: | ---: | ---: |
| US01 | 5 | 5 | 3 | 5 | 5 |
| US02 | 5 | 5 | 5 | 8 | 5 |
| US03 | 3 | 3 | 2 | 3 | 3 |
| US04 | 3 | 5 | 3 | 3 | 3 |
| US05 | 3 | 3 | 5 | 3 | 3 |
| US06 | 5 | 5 | 8 | 13 | 5 |
| US07 | 2 | 2 | 3 | 2 | 2 |
| US08 | 3 | 3 | 3 | 3 | 3 |
| US09 | 5 | 3 | 5 | 5 | 5 |
| US10 | 3 | 5 | 3 | 3 | 3 |
| US11 | 3 | 3 | 5 | 3 | 3 |
| US12 | 3 | 3 | 3 | 5 | 3 |
| US13 | 2 | 2 | 3 | 2 | 2 |

## Discussion of outlier — US06

- Initial votes: 5, 5, 8 and 13.
- The 13-point voter assumed the team would have to build a new secure file storage and malware scanning system.
- The 5-point voters assumed an existing approved upload/scanning service, a bounded PDF size limit, and a known claim attachment interface.
- The team would clarify the acceptance boundary: validate format and size, use the existing scan service, attach a successfully scanned document to the correct claim, and display its outcome.
- Illustrative second vote after discussing that assumption: 5, 5, 5, 5.
- **Proposed estimate: 5 points, conditional on availability of the approved service.** If it is unavailable, refine the story and estimate again; do not treat the initial estimate as confirmed.

## Estimated product backlog

| Order | Story ID | Epic | Summary | Proposed points |
| ---: | --- | --- | --- | ---: |
| 1 | US01 | Claim Registration | Register a motor claim | 5 |
| 2 | US02 | Claim Registration | Register a home claim | 5 |
| 3 | US03 | Claim Registration | Save a claim draft | 3 |
| 4 | US04 | Claim Registration | Resume a claim draft | 3 |
| 5 | US05 | Document Upload | Upload photographic evidence | 3 |
| 6 | US06 | Document Upload | Upload PDF evidence | 5 |
| 7 | US07 | Document Upload | Remove pending attachment | 2 |
| 8 | US08 | Claim Tracking | View current claim status | 3 |
| 9 | US09 | Claim Tracking | View claim status history | 5 |
| 10 | US10 | Claim Tracking | View outstanding documents | 3 |
| 11 | US11 | Settlement Notifications | Receive settlement approval update | 3 |
| 12 | US12 | Settlement Notifications | Receive settlement payment update | 3 |
| 13 | US13 | Settlement Notifications | Mark notifications as read | 2 |
| | | | **Total** | **45** |

## Backlog size by epic

| Epic | Story count | Points |
| --- | ---: | ---: |
| Claim Registration | 4 | 16 |
| Document Upload | 3 | 10 |
| Claim Tracking | 3 | 11 |
| Settlement Notifications | 3 | 8 |
| **Total** | **13** | **45** |

The proposed total is 45 points; the team must use capacity and readiness to choose work at Sprint Planning. This is not a forecast of elapsed time.
