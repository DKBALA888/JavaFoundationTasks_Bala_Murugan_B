# Task 04 — Acceptance Criteria for Claim Registration

The following Given / When / Then scenarios cover all four Claim Registration stories. US01 includes the required validation failure scenario.

## US01 — Register a motor claim

```gherkin
Scenario: Register a valid motor claim
Given an authenticated policyholder has an eligible motor policy
And enters the incident date, location and damage description
When the policyholder submits the motor claim
Then the portal records a submitted motor claim
And displays its unique claim reference.

Scenario: Validation failure — mandatory policy number missing
Given an authenticated policyholder is completing a motor claim
And the mandatory policy number is missing
When the policyholder selects Submit
Then the portal displays a clear policy-number validation message
And preserves the other entered details
And does not create a submitted claim or issue a claim reference.
```

## US02 — Register a home claim

```gherkin
Scenario: Register a valid home claim
Given an authenticated policyholder has an eligible home policy
And enters the incident date, property address and damage description
When the policyholder submits the home claim
Then the portal records a submitted home claim
And displays a unique claim reference.
```

## US03 — Save a claim draft

```gherkin
Scenario: Save an incomplete draft
Given an authenticated policyholder has entered some claim information
When the policyholder selects Save draft
Then the portal stores the entered information as a draft
And confirms that the draft has been saved
And does not mark it as a submitted claim.
```

## US04 — Resume a claim draft

```gherkin
Scenario: Resume a previously saved draft
Given an authenticated policyholder owns a saved claim draft
When the policyholder opens that draft
Then the portal displays the previously saved information
And allows the policyholder to continue editing it.
```
