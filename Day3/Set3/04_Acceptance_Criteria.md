# Task 4 — Given / When / Then Acceptance Criteria

Booking and cancellation stories are mandatory; remaining stories have criteria as useful refinement evidence.

## US01 — Find doctors by specialty

**Scenario: Find available doctors**

- Given the patient selects a specialty and hospital location
- When the patient searches
- Then the app displays matching doctors, or a clear no-results message.

## US02 — View available appointment slots

**Scenario: View slots**

- Given a doctor has published availability for the selected date
- When the patient opens the available-slots view
- Then only currently bookable slots are shown with local date and time.

## US03 — Book a selected appointment

**Scenario: Successful booking**

- Given an authenticated patient has selected a currently available slot
- When the patient confirms the appointment
- Then exactly one appointment is created; the slot becomes unavailable; the confirmation shows a unique appointment reference, doctor, date and time.

**Scenario: Slot already taken**

- Given a patient selects a slot that another patient has just successfully booked
- When the first patient attempts to confirm the stale slot
- Then the app explains that the slot is no longer available, creates no second appointment, and refreshes alternatives.

## US04 — View upcoming appointments

**Scenario: View own appointments**

- Given the authenticated patient has upcoming appointments
- When the patient opens My Appointments
- Then only the patient’s appointments are displayed with doctor, time and status.

## US05 — Reschedule an appointment

**Scenario: Reschedule succeeds**

- Given the authenticated patient owns an eligible booking and a new slot is still available
- When the patient confirms the new slot
- Then the booking is moved to the new slot and the previous slot is released as one atomic change.

**Scenario: New slot unavailable**

- Given the original appointment still exists but the selected replacement has been taken
- When the patient confirms rescheduling
- Then the original booking is retained and the app requests another slot.

## US06 — Cancel an appointment

**Scenario: Cancellation succeeds**

- Given an authenticated patient owns an eligible confirmed appointment
- When the patient confirms cancellation
- Then the appointment status becomes Cancelled, the slot is released once, and cancellation confirmation is displayed.

**Scenario: Cancellation is not allowed**

- Given the patient is not authorized to cancel the appointment or it is outside the configured cancellation policy
- When the patient requests cancellation
- Then the app rejects the request with an appropriate message; no appointment or slot state changes.

**Scenario: Already cancelled**

- Given the appointment is already Cancelled
- When the patient attempts to cancel again
- Then the app shows the existing Cancelled status without releasing capacity a second time.

## US07 — Set reminder preferences

**Scenario: Save preferences**

- Given the patient can manage reminder settings
- When the patient selects an available channel and saves
- Then the app stores the chosen preference and respects opt-out.

## US08 — Receive appointment reminder

**Scenario: Send timely reminder**

- Given a confirmed upcoming appointment has an opted-in supported channel and is due for its configured reminder
- When the reminder job runs
- Then one reminder is queued for that appointment and reminder window; no reminder is queued for cancelled appointments.

## US09 — Receive appointment-change notification

**Scenario: Send change update**

- Given a patient has a successfully changed appointment and enabled a supported notification channel
- When the reschedule or cancellation event is recorded
- Then a single appropriate change notification is queued with the updated information and no obsolete reminder remains scheduled.

## US10 — View doctor schedule

**Scenario: View authorized schedule**

- Given an authenticated doctor has a schedule for the selected date
- When the doctor opens the calendar
- Then the app displays that doctor’s appointment time and status only, with authorized patient information.

## US11 — Publish appointment availability

**Scenario: Publish valid availability**

- Given an authorized scheduling administrator specifies future non-overlapping slots for a doctor
- When the administrator publishes them
- Then the slots become available for booking and overlap rules are enforced.

## US12 — Block a vacant appointment slot

**Scenario: Block vacant slot**

- Given an authorized administrator selects an unbooked published slot
- When the administrator blocks it
- Then the slot is no longer bookable.

**Scenario: Protect existing booking**

- Given the selected slot already contains a confirmed appointment
- When the administrator requests blocking
- Then the system rejects the change and preserves the appointment.
