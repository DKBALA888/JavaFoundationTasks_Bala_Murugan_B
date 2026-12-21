# Task 06 — Jira Implementation, DoR and DoD

> This document contains the practical setup instructions and the proposed DoR/DoD checklists. Actual Jira publication, screenshots and exports are pending until you complete the steps in Jira.

## 1. Jira implementation

### Step 6.1 — Create an account and Scrum project

1. Open [Jira](https://www.atlassian.com/software/jira).
2. Sign in or register for Jira using the free plan.
3. Select **Spaces → Create space** (older interfaces may say Projects → Create project).
4. Select the **Software development** category and the **Scrum** template.
5. Choose **Team-managed**.
6. Enter the following project details and create the space.

| Field | Value |
| --- | --- |
| Project/space name | Grocery Delivery Application |
| Project key | GDA (or another available key) |
| Template | Scrum |
| Management type | Team-managed |

### Step 6.2 — Enable estimation

1. Open the project's settings.
2. Navigate to **Features**.
3. Enable Backlog, Sprints and Estimation where necessary.
4. Choose **Story points** as the estimation statistic.

### Step 6.3 — Create the three epics

1. Click **Create**.
2. Choose the Grocery Delivery Application project.
3. Set the work item type to **Epic**.
4. Enter the epic summary and objective from [Task 02](Task_02_Epics_and_User_Stories.md).
5. Click **Create**.
6. Repeat for all three epics: Browse and Search, Cart and Checkout, and Delivery Tracking.

### Step 6.4 — Create and link the 12 user stories

For each story:

1. Click **Create**.
2. Select the work item type **Story**.
3. Enter a summary using the story ID and name, for example, US05 — Add products to cart.
4. Paste the user story from [Task 02](Task_02_Epics_and_User_Stories.md) into the description.
5. Add the acceptance criteria from [Task 04](Task_04_Acceptance_Criteria.md) where listed.
6. Link the story to its parent epic using the Parent field or the backlog Epic panel.
7. Set the priority, MoSCoW label and story point estimate using the backlog table in [Task 05](Task_05_Prioritised_Backlog_and_Estimation.md).
8. Save the work item.

**Example work item: US05**

| Jira field | Value |
| --- | --- |
| Work item type | Story |
| Summary | US05 — Add products to cart |
| Description | As a customer, I want to add an available product to my cart so that I can purchase it later. |
| Parent | Cart and Checkout |
| Priority | Highest |
| Label | must-have |
| Story point estimate | 3 |
| Acceptance criteria | Paste both US05 scenarios from [Task 04](Task_04_Acceptance_Criteria.md). |

### Step 6.5 — Configure MoSCoW labels

Jira priority names can differ from MoSCoW, so use the proposed mapping below and explicitly record the MoSCoW label.

| MoSCoW | Jira priority (example) | Label |
| --- | --- | --- |
| Must Have | Highest | must-have |
| Should Have | High | should-have |
| Could Have | Medium | could-have |
| Won't Have | Lowest | wont-have |

Keep US12 in the backlog as a future candidate and do not schedule it for the current release.

### Step 6.6 — Rank the backlog

1. Open the **Backlog** view.
2. Drag the stories to match the rank order in [Task 05](Task_05_Prioritised_Backlog_and_Estimation.md).
3. Check that each story is associated with the correct parent epic.
4. Verify that the story point estimate and priority are recorded.
5. Keep the stories in the backlog before the first sprint. Do not start a sprint solely to complete the assignment.

### Step 6.7 — Record DoR and DoD

1. Create a separate Jira **Task** named **Definition of Ready and Definition of Done**.
2. Paste the checklists in the DoR/DoD section below into the description.
3. Optionally save those same checklists as a separate Word or PDF document and attach it to the task.
4. Save the task. It is documentation, not one of the 12 product stories, and is excluded from their story-point total.

## 2. Definition of Ready and Definition of Done

### Definition of Ready (DoR)

A user story is ready for sprint planning when:

- [ ] The story follows the As a / I want / so that format.
- [ ] The business value is clearly identified.
- [ ] INVEST criteria are satisfied.
- [ ] Acceptance criteria are defined.
- [ ] Dependencies are identified and manageable.
- [ ] The MoSCoW priority is assigned.
- [ ] The relative effort is estimated using Fibonacci story points.
- [ ] The Developers understand the requirements and believe the story can fit within a sprint.

The DoR is a proposed team working agreement, not a formal Scrum event or mandatory Scrum artifact.

### Definition of Done (DoD)

A product Increment or completed story satisfies the proposed Definition of Done when:

- [ ] The agreed functionality is implemented.
- [ ] All relevant acceptance criteria are satisfied.
- [ ] Code reviews are completed.
- [ ] Required unit and integration tests pass.
- [ ] No unresolved critical defects remain.
- [ ] Applicable security and performance requirements are met.
- [ ] Required technical and user documentation is updated.
- [ ] The work is integrated into a usable, releasable Increment.

## 3. Submission evidence

### Jira screenshots

Capture the actual project using Windows + Shift + S, or the screenshot tool on your device.

Recommended evidence to add to your GitHub repository:

| Suggested filename | What to capture |
| --- | --- |
| screenshots/jira-backlog.png | All 12 stories, ranked with priorities and points. |
| screenshots/jira-epics.png | The three epics and story relationships. |
| screenshots/jira-story-details.png | A story showing its description, acceptance criteria and points. |
| screenshots/jira-dor-dod.png | The documentation task with the DoR and DoD checklists. |
| jira-backlog.csv | CSV export from your Jira project. |
| DoR_DoD.pdf | Optional separate document containing the checklists in the DoR/DoD section below. |

**Note:** These are suggested filenames, not files already included in this repository. Add your own screenshots and exports; do not claim the examples are actual Jira work.

### Export the backlog from Jira

1. Open **Filters → Search work items**.
2. Filter results to the Grocery Delivery Application project (use your actual Jira project key).
3. Use the **Export** option and select **CSV — all fields**.
4. Save the export as **jira-backlog.csv**.
5. Verify the export contains the required story summaries, priorities, estimates and parent relationships.

### Suggested GitHub repository layout

```text
grocery-delivery-scrum/
├── README.md
├── Task_01_Product_Vision_and_Scrum_Roles.md
├── Task_02_Epics_and_User_Stories.md
├── Task_03_INVEST_Checklist.md
├── Task_04_Acceptance_Criteria.md
├── Task_05_Prioritised_Backlog_and_Estimation.md
├── Task_06_Jira_DoR_and_DoD.md
├── jira-backlog.csv
├── DoR_DoD.pdf
└── screenshots/
    ├── jira-backlog.png
    ├── jira-epics.png
    ├── jira-story-details.png
    └── jira-dor-dod.png
```

### Upload to GitHub

1. Sign in to [GitHub](https://github.com/).
2. Create a new repository, for example **grocery-delivery-scrum**.
3. Select **Add file → Upload files**.
4. Upload the main README, all six task Markdown files, and your actual Jira evidence files.
5. Enter a commit message such as **Add grocery delivery Scrum backlog assignment**.
6. Click **Commit changes**.
7. Open the repository and verify that GitHub renders the README correctly and includes the evidence.

### Final submission checklist

- [ ] Product vision statement and three Scrum roles with anti-patterns.
- [ ] Three epics and twelve complete user stories.
- [ ] INVEST evaluation and two rewritten stories.
- [ ] Given / When / Then criteria for five stories, including one negative scenario.
- [ ] A MoSCoW-prioritised backlog with Fibonacci story points.
- [ ] Planning Poker reference story justification and voting record (replace sample votes with actual votes when required).
- [ ] Three epics and twelve stories published in Jira.
- [ ] Definition of Ready and Definition of Done recorded in Jira.
- [ ] Actual Jira screenshot or CSV export attached to the repository.
- [ ] GitHub repository checked and ready for submission.

## 4. References

- [Atlassian — Create a new Jira space](https://support.atlassian.com/jira-software-cloud/docs/create-a-new-project/)
- [Atlassian — Use your Scrum backlog](https://support.atlassian.com/jira-software-cloud/docs/use-your-scrum-backlog/)
- [Atlassian — Enable the backlog and manage epics](https://support.atlassian.com/jira-software-cloud/docs/enable-the-backlog/)
- [Atlassian — Enable estimation](https://support.atlassian.com/jira-software-cloud/docs/enable-estimation/)
- [Atlassian — Export Jira work items in CSV format](https://support.atlassian.com/jira/kb/how-to-export-issues-from-jira-cloud-in-csv-format)
