# Airline Web Check-in --- Next Sprint Refinement: Top Five Stories

## Refinement objective

Prepare the next five highest-value stories so they are understandable,
appropriately sized, testable, and sufficiently independent for future
sprint planning. Estimates are illustrative planning points and should
be confirmed by the Developers.

## Top five candidate stories

  --------------------------------------------------------------------------
                  Rank ID              User story           Initial estimate
  -------------------- --------------- ---------------- --------------------
                     1 NS-01           As a passenger,                    13
                                       I want to        
                                       purchase an      
                                       eligible seat    
                                       upgrade so that  
                                       I can travel in  
                                       a preferred      
                                       cabin/seat.      

                     2 NS-02           As a passenger,                     8
                                       I want to change 
                                       my selected seat 
                                       before check-in  
                                       is finalized so  
                                       that I can       
                                       correct my       
                                       choice.          

                     3 NS-03           As a passenger,                     5
                                       I want to add or 
                                       verify my        
                                       frequent-flyer   
                                       number so that   
                                       my loyalty       
                                       details are      
                                       associated with  
                                       the trip.        

                     4 NS-04           As a passenger,                     5
                                       I want to        
                                       receive a        
                                       check-in         
                                       confirmation by  
                                       email so that I  
                                       can find it      
                                       later.           

                     5 NS-05           As a passenger,                     3
                                       I want to view   
                                       baggage          
                                       allowance and    
                                       relevant         
                                       restrictions so  
                                       that I can       
                                       prepare for my   
                                       flight.          
  --------------------------------------------------------------------------

## Refinement discussion

### NS-01 --- Seat upgrade payment (oversized; split)

**Original story:** As a passenger, I want to purchase an eligible seat
upgrade so that I can travel in a preferred cabin/seat.

**Why split it:** The original 13-point story combines offer discovery,
eligibility, payment authorization, booking update, and confirmation. It
has a significant external dependency on the payment gateway and is too
broad to deliver and validate as one small increment.

  ------------------------------------------------------------------------
  Split ID              Refined story                             Estimate
  --------------------- --------------------- ----------------------------
  NS-01A                As a passenger, I                                5
                        want to view          
                        available paid        
                        seat-upgrade offers   
                        and prices so that I  
                        can compare my        
                        options.              

  NS-01B                As a passenger, I                                3
                        want to confirm my    
                        chosen upgrade and    
                        see the payment       
                        amount before paying  
                        so that I can review  
                        the purchase.         

  NS-01C                As a passenger, I                                8
                        want to pay for the   
                        selected upgrade and  
                        receive a confirmed   
                        result so that my     
                        booking is updated    
                        only after successful 
                        payment.              
  ------------------------------------------------------------------------

**Re-estimation:** The original 13-point estimate is replaced by three
independently estimated stories of 5, 3, and 8 points (21 points in
total). The total increased because the split exposes separate work and
test cases that were underrepresented in the original estimate.
Estimates are not required to add up to the original; the Developers
should validate them using their team's reference stories.

**Important dependency:** NS-01C is not Ready until the payment sandbox
or an approved equivalent integration test environment is available,
payment outcomes are defined, and the booking-update contract is agreed.

### NS-02 --- Change selected seat (8 points)

Refinement questions: - Until what point can a passenger change a
seat? - Does changing a seat release the previous seat immediately? -
How are concurrent changes handled? - Are paid and restricted seats
excluded?

Draft acceptance criteria: - Passenger can select another eligible
available seat before check-in finalization. - The previous selection is
released only when the new selection is successfully reserved. - If the
new seat becomes unavailable, the existing valid selection remains
intact where supported by the service. - The final selected seat is
shown for confirmation.

### NS-03 --- Frequent-flyer details (5 points)

Refinement questions: - Which loyalty programs are supported? - Is
membership validation synchronous? - Can the passenger edit or remove a
number? - What personal data may be displayed?

Draft acceptance criteria: - Passenger can enter or verify a supported
membership number. - Invalid numbers receive a clear message. - The
number is stored only against the correct booking and is protected in
logs and UI.

### NS-04 --- Email confirmation (5 points)

Refinement questions: - Which email address is used and how is it
verified? - Is email delivery synchronous or asynchronous? - What
happens when the email provider is unavailable? - What information is
permitted in the email?

Draft acceptance criteria: - A successful check-in triggers one
confirmation email to the approved booking contact. - The email contains
the agreed confirmation details and no prohibited sensitive
information. - Delivery failure is logged safely and does not reverse a
successful check-in. - Duplicate sends are prevented or safely
controlled.

### NS-05 --- Baggage allowance (3 points)

Refinement questions: - Is baggage information based on route, fare,
cabin, or loyalty status? - What is the authoritative source? - How are
missing or outdated values handled?

Draft acceptance criteria: - Passenger sees the allowance applicable to
the current booking. - Units and included/excess baggage distinctions
are clear. - If authoritative information is unavailable, the UI directs
the passenger to an approved help source rather than inventing an
allowance.

## Definition of Ready for next sprint

A story is ready when: - The user and business outcome are clear and
prioritized. - Acceptance criteria are specific, testable, and include
relevant negative paths. - Dependencies, API contracts, and test data
are identified. - UX, accessibility, privacy, and security needs are
understood. - The story is small enough for the team's sprint
workflow. - Developers can estimate it and raise no unresolved critical
questions.

## Refinement output

NS-01 has been split into three stories. The team has clarified key
questions and drafted acceptance criteria for all five candidates.
NS-01C remains dependent on payment sandbox availability and should not
be selected until its integration test path is Ready.
