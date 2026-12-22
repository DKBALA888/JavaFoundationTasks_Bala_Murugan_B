# Airline Web Check-in --- Asynchronous Stand-up and Live Comparison

## Team context

The team is distributed across two time zones:

-   **India Standard Time (IST, UTC+5:30)**
-   **Central European Time (CET, UTC+1:00)**

The time difference is 4 hours 30 minutes during standard time and may
change with daylight-saving time. The team should confirm the applicable
offset when scheduling. A written asynchronous check-in avoids requiring
one group to join very early or very late.

## Asynchronous stand-up working agreement

-   Each team member posts an update in the shared team channel by
    **10:00 IST / 05:30 CET** (example schedule for standard time).
-   Use the same three prompts: progress toward the Sprint Goal, next
    work, and blockers.
-   Keep updates concise and specific; link to the relevant story or
    work item.
-   The Scrum Master reviews blockers and coordinates follow-up.
-   Do not use the written update as a substitute for collaboration when
    a blocker needs discussion.
-   Anyone who needs help tags the relevant teammate and proposes a
    short overlap call.
-   The team maintains a shared board so updates are visible to both
    time zones.

## Sample asynchronous stand-up --- Sprint Day 3

**Channel:** `#airline-checkin-sprint`

**Ananya --- Front-end developer (IST)**\
- **Since last update:** Completed the booking lookup form and connected
client-side validation for AC-01. - **Next:** Integrate the booking API
response and complete the invalid-booking state. - **Blockers:** Need
confirmation of the final wording for the booking-not-found message. -
**Sprint Goal:** AC-01 is progressing; no change to the goal.

**Marco --- Back-end developer (CET)**\
- **Since last update:** Completed the passenger and flight response
mapping for AC-02 and added service-level tests. - **Next:** Support the
seat-map API integration for AC-03. - **Blockers:** Payment sandbox is
unavailable; AC-05 is affected. - **Sprint Goal:** Core check-in work
continues. AC-05 is not in the committed sprint forecast.

**Priya --- QA engineer (IST)**\
- **Since last update:** Prepared synthetic booking test data and tested
the booking lookup happy path. - **Next:** Add negative-path tests for
invalid booking and service timeout; prepare seat-map test cases. -
**Blockers:** Waiting for the updated seat-status definitions. -
**Sprint Goal:** Test coverage is being built for AC-01 and AC-03.

**Lukas --- UI/UX designer (CET)**\
- **Since last update:** Shared the seat-map interaction and error-state
design. - **Next:** Review keyboard navigation and accessible labels
with the front-end developer. - **Blockers:** None. - **Sprint Goal:**
Design support is aligned with the seat-selection and error-guidance
stories.

**Kavya --- Integration engineer (IST)**\
- **Since last update:** Verified the check-in service contract and
documented timeout behavior for AC-04. - **Next:** Build the check-in
confirmation integration and duplicate-submit protection. -
**Blockers:** Need a stable integration environment window from the
platform team. - **Sprint Goal:** AC-04 remains on track, subject to
environment availability.

**Daniel --- Scrum Master (CET)**\
- **Since last update:** Opened IMP-01 with the payment-platform support
team and shared sanitized failure details. - **Next:** Follow up for
acknowledgement and restoration ETA; coordinate a safe mock strategy if
needed. - **Blockers:** Waiting for platform support response. -
**Sprint Goal:** Protecting the core check-in goal while the payment
dependency is handled separately.

## Scrum Master follow-up

1.  Ask the Product Owner to confirm the booking-not-found message.
2.  Get the authoritative seat-status definitions from the service
    owner.
3.  Confirm an integration-environment window for AC-04.
4.  Follow up on payment sandbox incident IMP-01 and publish the next
    update time.
5.  Arrange a short focused discussion only for issues that cannot be
    resolved in the channel.

## Asynchronous versus live stand-up

  -----------------------------------------------------------------------
  Aspect                  Asynchronous written    Live stand-up
                          stand-up                
  ----------------------- ----------------------- -----------------------
  Time-zone inclusion     Flexible; both time     Requires a shared
                          zones can contribute    meeting time, which may
                          during working hours.   inconvenience one
                                                  group.

  Transparency            Written record is       Verbal updates may be
                          searchable and easy to  forgotten unless
                          revisit.                recorded.

  Immediate clarification Slower; replies may be  Fast questions and
                          delayed.                clarification.

  Collaboration           Good for status         Easier to notice
                          visibility; complex     confusion and
                          issues need a separate  collaborate in real
                          discussion.             time.

  Meeting overhead        Lower scheduling        Fixed meeting time and
                          overhead; still         possible context
                          requires disciplined    switching.
                          updates.                

  Blocker handling        Blockers are visible,   Blockers can be
                          but resolution may need discussed immediately,
                          a follow-up call.       though the meeting can
                                                  become a
                                                  problem-solving
                                                  session.

  Best use                Distributed teams with  Co-located or
                          substantial time-zone   overlapping teams
                          separation.             needing quick
                                                  coordination.
  -----------------------------------------------------------------------

## Conclusion

For this distributed team, the asynchronous written stand-up is a
practical default because it includes both time zones without forcing an
inconvenient meeting. It should remain focused on progress toward the
Sprint Goal and blockers. The team should arrange a short live
conversation when rapid clarification or collaborative problem-solving
is necessary. Neither format should become an individual performance
report; the purpose is to coordinate the Developers' work toward the
Sprint Goal.
