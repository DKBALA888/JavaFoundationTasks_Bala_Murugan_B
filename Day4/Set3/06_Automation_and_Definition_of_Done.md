# Task 6 — How Automation Supports the Definition of Done

Automation helps the team apply the Definition of Done consistently and provides fast feedback before work is integrated.

- **Unit tests:** Automatically verify that individual functions and components behave as expected. For certificate download, tests can cover eligibility rules, certificate data, file generation, and error cases.
- **Linting and static checks:** Detect formatting problems, suspicious code patterns, and maintainability issues early. This keeps the codebase consistent and reduces avoidable defects.
- **Build and CI pipeline:** On each pull request or commit, the pipeline can install dependencies, compile the application, run unit tests, run lint/static checks, and report failures. The team can add integration, security, and artifact checks where appropriate.
- **Reliable evidence:** A successful pipeline gives repeatable evidence that required automated checks passed. It does not replace code review, acceptance testing, security review, or other human checks in the Definition of Done.

## Example Definition of Done checks
- Code is reviewed and merged.
- Unit tests pass.
- Lint/static checks pass.
- Build and required CI pipeline stages pass.
- Acceptance criteria are verified.
- Relevant integration and security checks are completed.
- User-facing documentation or release notes are updated where required.

Automation supports quality; it does not make an unfinished story “Done” merely because the pipeline is green. The Product Backlog Item must satisfy the complete, agreed Definition of Done.
