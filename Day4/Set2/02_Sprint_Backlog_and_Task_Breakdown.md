# Airline Web Check-in --- Sprint Backlog and Task Breakdown

## Sprint Goal

Enable passengers to retrieve a booking, verify journey details, select
a seat, and complete check-in with a confirmation/boarding pass. Keep
paid seat upgrades out of the committed scope while the payment sandbox
is unavailable.

## Sprint forecast

  -------------------------------------------------------------------------
  Story ID      Story                    Points Priority      Status at
                                                              planning
  ------------- ------------- ----------------- ------------- -------------
  AC-01         Retrieve                      5 Must          Selected
                booking                                       

  AC-02         Review                        3 Must          Selected
                passenger and                                 
                flight                                        
                details                                       

  AC-03         View and                      8 Must          Selected
                select an                                     
                available                                     
                seat                                          

  AC-04         Confirm                       8 Must          Selected
                check-in and                                  
                generate                                      
                boarding pass                                 

  AC-06         Display clear                 3 Should        Selected
                errors and                                    
                recovery                                      
                guidance                                      

  AC-05         Pay for seat                  8 Later /       Not committed
                upgrade                         blocked       
  -------------------------------------------------------------------------

**Committed forecast: 27 story points.** This is based on the planning
assumption of a 30-point recent velocity and a conservative buffer.
Capacity is 33.6 focused person-days (48 gross person-days × 70% focus
factor); do not convert person-days directly into points.

## Task breakdown

### AC-01 --- Retrieve booking (5 points)

-   Confirm booking lookup API contract and required fields.
-   Build booking-reference and surname input form.
-   Add client-side format validation.
-   Connect the form to the booking service.
-   Handle booking-not-found and service-unavailable responses.
-   Add unit and integration tests.
-   Verify keyboard navigation and accessible labels.

**Acceptance criteria** - Given valid booking details, the matching
booking is retrieved. - Given an invalid or unknown booking, a safe and
understandable message is displayed. - Given a service failure, the
passenger can retry without losing entered details. - Personal
information is not exposed in logs or error messages.

### AC-02 --- Review passenger and flight details (3 points)

-   Agree the fields to display with the Product Owner.
-   Map booking-service response fields to the UI.
-   Build the passenger/flight summary panel.
-   Add loading and error states.
-   Add tests for correct mapping and privacy masking.

**Acceptance criteria** - Passenger name and relevant flight details
match the retrieved booking. - Sensitive data is masked or omitted
according to policy. - Loading and failure states are clear and
accessible.

### AC-03 --- View and select an available seat (8 points)

-   Confirm seat-map API and seat-status definitions.
-   Render the seat map with available, occupied, blocked, and selected
    states.
-   Add seat eligibility rules.
-   Implement seat selection and selected-seat summary.
-   Revalidate availability before final confirmation.
-   Handle a seat becoming unavailable.
-   Add responsive, keyboard, and screen-reader support.
-   Add unit and integration tests.

**Acceptance criteria** - Only eligible available seats can be
selected. - Occupied or blocked seats cannot be selected. - If a seat
becomes unavailable, the passenger is informed and can choose another. -
The selected seat is clearly identified before check-in confirmation.

### AC-04 --- Confirm check-in and generate boarding pass (8 points)

-   Confirm check-in service contract and eligibility rules.
-   Add a review-before-confirmation step.
-   Prevent accidental duplicate submissions.
-   Call the check-in service and handle response states.
-   Display confirmation and boarding-pass details.
-   Add retry and failure handling.
-   Add integration tests for success, timeout, and duplicate-submit
    cases.

**Acceptance criteria** - Eligible passengers can confirm check-in. - A
successful check-in displays a unique confirmation and boarding-pass
details. - Repeated clicks do not create duplicate check-ins. - A failed
check-in is not presented as successful.

### AC-06 --- Error and recovery guidance (3 points)

-   Agree user-facing messages for known error categories.
-   Add retry and support guidance where appropriate.
-   Ensure messages do not reveal internal service or security details.
-   Add tests for error-state rendering and recovery actions.

**Acceptance criteria** - The passenger sees a useful message for a
recoverable failure. - Retry is offered only when safe. - Technical
details and sensitive data are not exposed.

## Cross-story activities

-   Daily integration and build verification.
-   Product Owner clarification of acceptance criteria.
-   Test data preparation and environment checks.
-   Code review, regression testing, and accessibility checks.
-   Sprint Review preparation and release notes.

## Dependency and scope control

AC-05 (paid seat upgrade) depends on the payment-gateway sandbox. It is
excluded from the 27-point forecast until the sandbox is restored or an
approved, secure mock/stub and test strategy are available. The team
must not simulate a successful real payment in production or bypass
payment controls. If the dependency returns during the sprint, the
Product Owner and Developers may reassess scope without jeopardizing the
Sprint Goal.
