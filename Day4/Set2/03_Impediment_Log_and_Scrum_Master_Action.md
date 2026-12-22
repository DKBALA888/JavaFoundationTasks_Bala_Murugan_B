# Airline Web Check-in --- Impediment Log and Scrum Master Action

## Impediment record

  -----------------------------------------------------------------------
  Field                               Details
  ----------------------------------- -----------------------------------
  Impediment ID                       IMP-01

  Date identified                     Sprint Day 3 (illustrative)

  Description                         The payment-gateway sandbox
                                      required to develop and test the
                                      paid seat-upgrade story (AC-05) is
                                      unavailable. Requests fail or
                                      cannot be completed, preventing
                                      reliable end-to-end payment
                                      testing.

  Impact                              AC-05 cannot be safely completed or
                                      validated. Integration work and
                                      testing may be delayed. The team
                                      risks wasting time, carrying
                                      unverified payment code, or
                                      jeopardizing the Sprint Goal if it
                                      continues to treat the story as
                                      deliverable.

  Severity                            High for AC-05; currently contained
                                      because AC-05 is outside the
                                      committed sprint forecast.

  Owner                               Scrum Master owns impediment
                                      removal and coordination;
                                      payment-platform/support team owns
                                      sandbox restoration.

  Escalation path                     Scrum Master → payment-platform
                                      service owner/support queue →
                                      engineering manager or vendor
                                      account/escalation contact →
                                      Product Owner for scope and
                                      priority decision.

  Expected resolution                 Request an incident acknowledgement
                                      and ETA within 1 business day;
                                      target sandbox restoration or an
                                      approved test alternative within 2
                                      business days. These are proposed
                                      service targets, not confirmed
                                      vendor commitments.

  Status                              Open --- awaiting platform response
                                      (illustrative).

  Workaround                          Continue non-payment check-in
                                      stories. Use a contract-tested mock
                                      only for isolated development if
                                      approved; do not claim real payment
                                      integration is tested.
  -----------------------------------------------------------------------

## Scrum Master action plan

1.  **Make the impediment visible.** Record the failure, affected story,
    evidence, start time, and business impact on the team's impediment
    board.
2.  **Verify the issue.** Ask a developer to confirm whether the failure
    is caused by sandbox outage, credentials, network access,
    configuration, or an expired test account. Avoid assuming the cause.
3.  **Contact the service owner.** Open a support incident with
    timestamps, correlation IDs, environment, and sanitized error
    details. Do not include cardholder or passenger personal data.
4.  **Escalate appropriately.** If there is no acknowledgement within
    the agreed response window, contact the payment-platform owner and
    engineering manager; involve the vendor contact if the sandbox is
    vendor-managed.
5.  **Protect the Sprint Goal.** Work with the Product Owner and
    Developers to keep AC-05 out of the committed sprint forecast and
    prioritize the core check-in journey.
6.  **Enable safe parallel work.** If useful, agree a contract mock/stub
    for UI and error-path development. Clearly label mock results and
    keep real sandbox integration tests pending.
7.  **Communicate and follow up.** Share status and next update time
    with the team and Product Owner. Review the impediment at each daily
    Scrum until resolved.
8.  **Verify restoration.** Run a connectivity smoke test, confirm test
    credentials and payment outcomes, then execute integration tests for
    success, decline, timeout, and cancellation paths.
9.  **Close and learn.** Record resolution time and root cause; agree
    preventive actions such as sandbox health monitoring, test-account
    rotation, and an escalation contact list.

## Sample escalation message

**Subject: High-priority support request --- payment sandbox unavailable
for airline seat-upgrade testing**

The payment sandbox used by the Airline Web Check-in team is currently
unavailable. This blocks reliable integration and end-to-end validation
of the paid seat-upgrade story. Please confirm whether there is an
active incident, provide an estimated restoration time, and advise
whether an approved alternate test endpoint is available. We can provide
sanitized timestamps, request IDs, and error details. No real passenger
or payment data will be shared.

## Decision and outcome

Until restoration is verified, AC-05 remains uncommitted. The team
continues delivery of booking retrieval, journey review, seat selection,
check-in confirmation, and safe error handling. The Scrum Master
facilitates removal of the external impediment; the Scrum Master does
not take over the team's technical work or unilaterally change the
Sprint Goal.
