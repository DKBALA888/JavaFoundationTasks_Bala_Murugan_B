# Task 05 — Prioritised Backlog and Estimation

These stories and estimates describe the proposed grocery delivery application for the academic assignment.

### 5.1 MoSCoW prioritisation

| Category | Meaning |
| --- | --- |
| Must Have | Essential functionality required for the initial release. |
| Should Have | Valuable functionality that can be delivered after the essentials. |
| Could Have | Optional functionality if capacity permits. |
| Won't Have | Explicitly outside the current release scope; may be reconsidered later. |

### 5.2 Fibonacci story points

The team uses the Fibonacci-based scale: **1, 2, 3, 5, 8, 13, 21**.

Story points represent relative effort, complexity and uncertainty, rather than a fixed number of hours.

### 5.3 Planning Poker process

1. The Product Owner explains the story and its purpose.
2. Developers clarify requirements, identify dependencies and discuss risks.
3. Each developer privately chooses an estimate from the Fibonacci scale.
4. Developers reveal all estimates simultaneously.
5. The highest and lowest voters explain their reasoning.
6. The team discusses differences and votes again until it reaches a shared estimate or decides to refine the story further.

### Reference story

**US05 — Add products to cart (3 story points)**

US05 is selected as the reference because it has a clear objective, moderate implementation complexity, understandable dependencies and testable outcomes. It includes checking stock, updating the cart and calculating the cart total.

Compared with US05, viewing product details is simpler (2 points), while placing an order requires more validation and order persistence (5 points).

### Illustrative Planning Poker voting record

The votes below demonstrate the method; they are not evidence of an actual team meeting. In a real session, replace these with votes from the participating developers.

| Story | Developer 1 | Developer 2 | Developer 3 | Developer 4 | Final proposed points |
| --- | ---: | ---: | ---: | ---: | ---: |
| US01 | 3 | 3 | 2 | 3 | 3 |
| US02 | 5 | 3 | 5 | 5 | 5 |
| US03 | 2 | 2 | 3 | 2 | 2 |
| US04 | 3 | 2 | 3 | 3 | 3 |
| US05 | 3 | 5 | 3 | 2 | 3 |
| US06 | 3 | 3 | 5 | 3 | 3 |
| US07 | 3 | 2 | 3 | 3 | 3 |
| US08 | 5 | 8 | 5 | 5 | 5 |
| US09 | 2 | 3 | 2 | 2 | 2 |
| US10 | 5 | 5 | 3 | 5 | 5 |
| US11 | 5 | 8 | 5 | 5 | 5 |
| US12 | 8 | 13 | 8 | 8 | 8 (tentative) |

### 5.4 Final prioritised product backlog

| Rank | Story ID | Epic | Summary | MoSCoW | Story points |
| ---: | --- | --- | --- | --- | ---: |
| 1 | US01 | Browse and Search | Browse products | Must Have | 3 |
| 2 | US02 | Browse and Search | Search products | Must Have | 5 |
| 3 | US03 | Browse and Search | View product details | Must Have | 2 |
| 4 | US05 | Cart and Checkout | Add products to cart | Must Have | 3 |
| 5 | US06 | Cart and Checkout | Update cart | Must Have | 3 |
| 6 | US07 | Cart and Checkout | Enter delivery address | Must Have | 3 |
| 7 | US08 | Cart and Checkout | Place an order | Must Have | 5 |
| 8 | US09 | Delivery Tracking | Order confirmation | Must Have | 2 |
| 9 | US10 | Delivery Tracking | View order status | Should Have | 5 |
| 10 | US11 | Delivery Tracking | Delivery notifications | Should Have | 5 |
| 11 | US04 | Browse and Search | Filter products | Could Have | 3 |
| 12 | US12 | Delivery Tracking | Live delivery tracking | Won't Have | 8 (tentative) |
| | | | **Total** | | **47** |

| Category | Number of stories | Total points |
| --- | ---: | ---: |
| Must Have | 8 | 26 |
| Should Have | 2 | 10 |
| Could Have | 1 | 3 |
| Won't Have | 1 | 8 |
| **Total** | **12** | **47** |

**Current release candidate scope:** 39 story points, excluding US12. This is not a sprint commitment; the team should select work based on its capacity, readiness and Sprint Goal.
