# Airline Web Check-in --- Sprint Review Agenda and Demo Script

## Sprint Review purpose

Inspect the increment with stakeholders, discuss progress toward the
Sprint Goal, gather feedback, and adapt the Product Backlog. The Sprint
Review is a collaborative working session, not merely a presentation or
a sign-off meeting.

## Proposed 60-minute agenda

  ------------------------------------------------------------------------
                          Time Topic                 Lead
  ---------------------------- --------------------- ---------------------
                      0--5 min Welcome, purpose, and Scrum Master
                               Sprint Goal           

                     5--10 min Sprint forecast       Product Owner
                               versus completed      
                               work; explain any     
                               changes               

                    10--35 min Demonstration of      Developers
                               completed check-in    
                               journey               

                    35--45 min Acceptance-criteria   Developers / QA
                               walkthrough, known    
                               limitations, and      
                               questions             

                    45--55 min Stakeholder feedback  All
                               and product           
                               implications          

                    55--60 min Backlog updates,      Product Owner
                               decisions, and next   
                               steps                 
  ------------------------------------------------------------------------

## Demo preparation

-   Use a designated test environment and synthetic booking data.
-   Confirm the build and test accounts before the meeting.
-   Prepare one eligible booking, one invalid booking, and one
    seat-unavailable scenario.
-   Ensure no real passenger, payment, or other sensitive data is
    displayed.
-   Have screenshots or a short recording available only as a fallback.
-   Clearly identify any mocked behavior; do not represent a mock as a
    live integration.
-   Confirm that only stories meeting the Definition of Done are
    presented as Done.

## Demonstration script

### 1. Opening and goal (2 minutes)

**Presenter:** "This sprint's goal was to let an eligible passenger
retrieve a booking, verify journey details, select an available seat,
and complete check-in with a confirmation. We will demonstrate the
completed parts of that journey and call out any limitations."

### 2. Retrieve booking --- AC-01 (5 minutes)

**Action:** Open the check-in page and enter a valid synthetic booking
reference and surname.

**Say:** "The passenger can retrieve the correct booking using the
required details."

**Acceptance criteria to verify** - Valid details retrieve the matching
booking. - Unknown or invalid details show a safe, understandable
message. - Service failure provides a safe retry path. - Sensitive
information is not exposed.

**Negative-path demo:** Enter an invalid reference and show the
validation/error message.

### 3. Review passenger and flight details --- AC-02 (4 minutes)

**Action:** Display the retrieved passenger and flight summary.

**Say:** "The page shows the agreed journey details so the passenger can
verify the booking before proceeding."

**Acceptance criteria to verify** - Displayed details match the booking
response. - Sensitive fields follow masking/privacy rules. - Loading and
failure states are clear.

### 4. Select a seat --- AC-03 (7 minutes)

**Action:** Open the seat map, select an available seat, and show the
selected-seat summary.

**Say:** "Available seats can be selected, while occupied or blocked
seats cannot. Availability is checked again before final confirmation."

**Acceptance criteria to verify** - Only eligible available seats can be
selected. - Occupied and blocked seats cannot be selected. - A seat that
becomes unavailable produces a clear message and allows another
choice. - The selected seat is visible before finalizing check-in.

### 5. Confirm check-in and boarding pass --- AC-04 (7 minutes)

**Action:** Review the check-in details and confirm using a synthetic
test booking.

**Say:** "After a successful service response, the passenger sees the
check-in confirmation and boarding-pass details. The interface prevents
accidental duplicate submission."

**Acceptance criteria to verify** - Eligible passengers can complete
check-in. - Successful check-in displays the confirmation and
boarding-pass details. - Repeated clicks do not create duplicate
check-ins. - Failure is never shown as success.

### 6. Error and recovery guidance --- AC-06 (3 minutes)

**Action:** Trigger a controlled service-error response in the test
environment.

**Say:** "The passenger receives a clear, safe explanation and an
appropriate next step, without internal technical details."

**Acceptance criteria to verify** - Recoverable failures show useful
guidance. - Retry is offered only when safe. - Internal service details
and sensitive data are not exposed.

### 7. Payment sandbox impediment (2 minutes)

**Presenter:** "The paid seat-upgrade story was not included in the
committed sprint forecast because the payment sandbox became
unavailable. We have escalated the issue and will resume end-to-end
payment validation when the sandbox or an approved test alternative is
available. We are not presenting payment as completed."

## Stakeholder discussion prompts

-   Does the check-in flow support the passenger's needs?
-   Are the displayed booking and seat details sufficient?
-   Are error messages and recovery actions understandable?
-   Are there policy, accessibility, or operational cases missing?
-   Should the next sprint prioritize seat upgrades, seat changes,
    loyalty details, email confirmation, or baggage information?

## Review close and outcomes

The Product Owner records feedback and updates backlog ordering. The
team captures follow-up items, unresolved defects, and decisions. The
Sprint Review does not automatically mean every forecast story is Done;
completion is determined by the Definition of Done and the actual
increment.
