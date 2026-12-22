# Airline Web Check-in --- Sprint Planning

## 1. Scenario and sprint assumptions

The team is developing an airline web check-in experience. During the
sprint, the payment-gateway sandbox required by the seat-upgrade story
becomes unavailable.

  -----------------------------------------------------------------------
  Item                                Assumption
  ----------------------------------- -----------------------------------
  Team                                6 delivery-team members

  Sprint duration                     8 working days

  Focus factor                        70%

  Sprint length                       8 working days

  Planning unit                       Person-days, then story points

  Recent team velocity                30 story points (assumed from the
                                      previous comparable sprint)
  -----------------------------------------------------------------------

**Capacity calculation**

-   Gross capacity = 6 members × 8 working days = **48 person-days**.
-   Effective capacity = 48 × 70% = **33.6 focused person-days**.
-   For planning, round down to **33 focused person-days** to avoid
    overcommitting.

Capacity is measured in focused person-days, not story points. Story
points are selected using the team's historical velocity and the
complexity of the work. Assuming a recent velocity of 30 points, commit
to **27 story points** (approximately 90% of the assumed velocity)
because the sprint is short and the team has delivery and integration
uncertainty. Revisit this commitment if the team's actual velocity
differs.

## 2. Sprint Goal

**Sprint Goal:** Enable eligible passengers to complete the core web
check-in journey by retrieving their booking, confirming passenger and
flight details, selecting an available seat, and generating a check-in
confirmation/boarding pass, while keeping the seat-upgrade payment
integration safely isolated until the payment sandbox is restored.

## 3. Candidate stories and selection

  ------------------------------------------------------------------------
  ID               User story                      Points Sprint decision
  ---------------- ---------------- --------------------- ----------------
  AC-01            As a passenger,                      5 Select
                   I want to                              
                   retrieve my                            
                   booking using my                       
                   booking                                
                   reference and                          
                   surname so that                        
                   I can start                            
                   check-in.                              

  AC-02            As a passenger,                      3 Select
                   I want to review                       
                   passenger and                          
                   flight details                         
                   so that I can                          
                   verify the                             
                   correct journey.                       

  AC-03            As a passenger,                      8 Select
                   I want to view                         
                   available seats                        
                   and select an                          
                   eligible seat so                       
                   that I can                             
                   choose where to                        
                   sit.                                   

  AC-04            As a passenger,                      8 Select
                   I want to                              
                   confirm check-in                       
                   and receive a                          
                   boarding pass so                       
                   that I have                            
                   proof of                               
                   check-in.                              

  AC-05            As a passenger,                      8 Do not commit
                   I want to pay                          until sandbox
                   for a seat                             access is
                   upgrade so that                        restored
                   I can purchase a                       
                   premium seat.                          

  AC-06            As a passenger,                      3 Select if
                   I want to see a                        capacity remains
                   clear check-in                         
                   error and                              
                   recovery                               
                   guidance so that                       
                   I know what to                         
                   do when a                              
                   service fails.                         
  ------------------------------------------------------------------------

The selected core stories AC-01 to AC-04 total **24 points**. AC-06 adds
3 points, bringing the planned commitment to **27 points**. AC-05 is
held out because its external payment dependency is currently
unavailable. If the team has not previously completed comparable work at
this velocity, the Product Owner and Developers should use the team's
actual historical data instead of treating the assumed 30 points as
fact.

## 4. Definition of Ready (DoR) checks

The Definition of Ready is a team working agreement, not a
Scrum-mandated artifact. Each selected story should meet these checks
before sprint commitment:

  -----------------------------------------------------------------------
  Story                               DoR checks
  ----------------------------------- -----------------------------------
  AC-01 --- Retrieve booking          User value and flow are clear;
                                      booking-reference and surname
                                      validation rules are documented;
                                      API contract and test data are
                                      available; privacy/security
                                      requirements are understood;
                                      acceptance criteria and negative
                                      cases are testable; dependencies
                                      are identified.

  AC-02 --- Review details            Required passenger and flight
                                      fields are agreed; source API and
                                      response mapping are known;
                                      masking/privacy rules are defined;
                                      loading, empty, and error states
                                      are described; acceptance criteria
                                      are testable; design is available.

  AC-03 --- Seat selection            Seat-map source and seat-status
                                      meanings are agreed; availability
                                      and eligibility rules are
                                      documented; concurrent seat
                                      selection behavior is clarified;
                                      unavailable/blocked-seat cases are
                                      covered; accessible interaction and
                                      responsive design are considered;
                                      test data is available.

  AC-04 --- Check-in confirmation     Check-in eligibility and
                                      finalization rules are clear;
                                      confirmation/boarding-pass format
                                      is agreed; duplicate-submit and
                                      retry behavior are defined;
                                      downstream service contract is
                                      known; success and failure criteria
                                      are testable; security and
                                      personal-data handling are
                                      reviewed.

  AC-06 --- Error guidance            Error categories and user-facing
                                      messages are agreed; retry/help
                                      routes are defined; no sensitive
                                      technical details are exposed;
                                      accessibility and localization
                                      needs are considered; acceptance
                                      criteria cover service failure and
                                      recovery.
  -----------------------------------------------------------------------

## 5. Risks and planning notes

1.  The payment sandbox is unavailable; AC-05 is not part of the
    committed scope until a working test path exists.
2.  Seat availability may change between display and confirmation; the
    team must handle stale availability gracefully.
3.  Integration with booking and check-in services may affect delivery;
    validate contracts early.
4.  The Sprint Goal is the commitment; the selected story list is a
    forecast and may be renegotiated with the Product Owner as learning
    occurs.

## 6. Definition of Done reminder

A story is Done only when its agreed acceptance criteria pass, code is
reviewed and integrated, automated tests pass, security/privacy checks
are completed where applicable, no critical defects remain, and the
increment is usable in the agreed test environment. Documentation and
demo readiness are included where required by the team's Definition of
Done.
