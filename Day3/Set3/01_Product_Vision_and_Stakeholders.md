# Task 1 — Product Vision and Stakeholders

## Product vision

For patients of the hospital group who need convenient access to doctors, the Hospital Appointment Booking application is a mobile self-service service that allows them to discover doctors, reserve, reschedule or cancel appointments and receive reminders. Unlike booking solely through telephone or reception desks, it gives patients access to current availability and confirmation while allowing authorized hospital staff to manage doctor schedules, reducing administrative effort and avoiding duplicate bookings.

## Stakeholder mapping

| Stakeholder | Mapped role | Responsibility |
| --- | --- | --- |
| Hospital operations manager | Product Owner | Owns product goal, orders backlog, clarifies policy and balances patient and hospital value. |
| Hospital-appointed Agile facilitator | Scrum Master | Coaches Scrum, facilitates events, removes impediments and supports team improvement. |
| Mobile app developer | Developer | Builds and tests mobile workflows. |
| Backend/API developer | Developer | Implements scheduling, concurrency rules, data access and notifications. |
| QA/test engineer | Developer | Designs and executes validation, integration and usability tests as part of the Scrum Team. |
| UX designer | Developer | Designs accessible user journeys and validates usability. |
| Patients | Customer | Book and manage appointments; provide feedback. |
| Doctors | Customer | Use schedules and communicate clinical availability to scheduling staff. |
| Reception and hospital scheduling staff | Customer | Maintain availability and communicate operational constraints. |
| Hospital privacy/security representative | Customer (internal stakeholder) | Supplies privacy and security requirements and reviews feedback with the Product Owner. |

Customer is a stakeholder category here, not an official Scrum Team accountability. Product Owner, Scrum Master and Developers are the three Scrum accountabilities. One accountable Product Owner is assumed. Implementation uses fictitious test data only.

## Initial scope and constraints

Authentication and authorization, available slots, booking, rescheduling, cancellation, reminders and staff scheduling are in scope. Medical diagnosis, emergency triage, payments and electronic health records are outside this assignment. Reminder timing and cancellation policy are configurable business rules to be agreed during refinement. The app is not an emergency service.
