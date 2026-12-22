# Task 5 — Sprint Retrospective

## Purpose
Inspect how the sprint went, identify improvements, and agree on a small number of actions that can be completed and reviewed in the next sprint.

## Start — What should the team begin doing?
- Start confirming API contracts and external dependencies before sprint commitment.
- Start breaking large stories into smaller, independently testable slices.
- Start checking integration readiness during the sprint rather than waiting until the end.

## Stop — What should the team stop doing?
- Stop treating partially completed stories as completed velocity.
- Stop starting integration work when required API details are unknown and no agreed mock is available.
- Stop adding urgent scope without discussing its impact on the Sprint Goal and existing work.

## Continue — What is working and should continue?
- Continue holding a short, focused Daily Scrum.
- Continue collaborating with the Product Owner on priority and acceptance criteria.
- Continue maintaining automated tests and keeping the Definition of Done visible.

## Three SMART action items

| # | SMART action | Owner | Measure / deadline |
|---|---|---|---|
| 1 | For every story with an external API dependency, document the endpoint, authentication, request/response schema, error handling, and named API owner before sprint planning is completed. | Product Owner + API owner; Scrum Master tracks | 100% of API-dependent stories meet this checklist by the next sprint planning meeting. |
| 2 | Split any story estimated above 8 points into smaller, independently testable stories or slices during refinement. | Developers + Product Owner | Review all stories above 8 points and record the split or rationale before the next sprint planning meeting. |
| 3 | Add automated unit-test and lint checks to the pull-request pipeline and require them to pass before merge. | Developer / DevOps owner | Pipeline checks enabled for the certificate service repository within the next sprint; zero failed required checks bypassed without an approved exception. |

## Retrospective close
The Scrum Master records the actions, owners, and due dates, then checks progress in the next retrospective. The team should focus on learning and improving the system of work rather than blaming individuals.
