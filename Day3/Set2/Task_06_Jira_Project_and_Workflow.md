# Task 06 — Jira Project, Workflow, Epics and Definition of Done

> This is a step-by-step implementation guide. Create the actual project in your Jira account; no real Jira work items, board export or screenshots are included in this package.

## Step 1 — Create a new Scrum project

1. Sign in to [Jira](https://www.atlassian.com/software/jira).
2. Choose **Spaces → Create space → Software development → Scrum → Use template**.
3. Enter the following details:

| Field | Value |
| --- | --- |
| Name | Insurance Claims Portal |
| Key | ICP (or any available key) |
| Management type | Team-managed |
| Template | Scrum |
| Access | Private or restricted where available; use fictional examples only |

4. Leave the standard Epic, Story, Task and Bug work types enabled. Create the space and skip team invitations for an individual academic exercise.

## Step 2 — Enable story point estimation

Go to **Space settings → Features → Estimation** and select **Story points**. Check that Backlog and Sprints are enabled.

## Step 3 — Configure the four workflow states

The default board has To Do, In Progress and Done. Add the missing **In Review** status and column:

1. Open the **Board** view.
2. Use the board's column-add control (+) to add a column named **In Review**, if your team-managed board supports direct column creation.
3. If the control is not available, open **Space settings → Columns and statuses** (or the board settings menu). Create/select an **In Review** status with category **In progress**, and map it to its own column.
4. Position the column between In Progress and Done.
5. Open a Story and verify its status dropdown includes To Do, In Progress, In Review and Done. If the new status is not selectable, edit the Story workflow under Space settings → Work types → Story and add the status and appropriate transitions.

| Status | Meaning |
| --- | --- |
| To Do | Ready or planned, not started. |
| In Progress | Work is being performed. |
| In Review | Work awaits review or testing; a failed review returns it to In Progress. |
| Done | All applicable Definition of Done criteria are met. |

Keep proposed stories in To Do until actual work begins. Do not mark any story Done simply to generate a screenshot.

## Step 4 — Create four epics

Use the blue **Create** button, select work type **Epic**, and enter each epic name and objective from [Task 02](Task_02_Epics_and_User_Stories.md).

- Claim Registration
- Document Upload
- Claim Tracking
- Settlement Notifications

## Step 5 — Create and link all 13 stories

Use the **Create** button and select **Story**. Copy each summary and description from [Task 02](Task_02_Epics_and_User_Stories.md). Include the corresponding scenarios from [Task 04](Task_04_Claim_Registration_Acceptance_Criteria.md) for US01–US04.

Use the Parent field to assign the matching epic. If Parent is missing, open the backlog, activate Epic panel in View settings and drag stories into their relevant epic, or select the story menu and use Add parent.

Enter each numeric Story point estimate from [Task 05](Task_05_Planning_Poker_and_Estimated_Backlog.md). The 13 estimates total 45 story points. Leave the stories in To Do; do not assign completed work without actual implementation.

## Step 6 — Attach the Definition of Done

1. Click **Create** and choose the work type **Task**.
2. Summary: **Definition of Done — Insurance Claims Portal**.
3. Paste the entire checklist from [Insurance_Definition_of_Done.md](Insurance_Definition_of_Done.md) into the description.
4. Open the Task and use **Add attachment** to upload the actual Markdown file.
5. Optionally add the label `documentation`; leave the points blank because this is not one of the 13 estimated product stories.

## Step 7 — Capture the required evidence

Take authentic screenshots from your own Jira account:

| Suggested file | Evidence |
| --- | --- |
| Jira_Board.png | Board configuration showing four workflow columns. |
| Jira_Backlog.png | All 13 stories and their estimates, ideally with total 45. |
| Jira_Epics.png | Four epics with the linked stories. |
| Jira_Story_Details.png | US01 with positive and negative acceptance criteria, epic and points. |
| Jira_DoD_Attachment.png | Documentation task, pasted Definition of Done and attached file. |

The Scrum board may contain no active-sprint cards if the team has not started work. Capture its four configured columns and the populated backlog separately rather than inventing development progress. If your instructor specifically requires demonstrating a sprint, agree the demonstration scope with them and clearly label simulated states.

## Step 8 — Export actual Jira work items

In your project, open List or Filters → Search work items. Filter for the actual insurance project key, then choose the Export menu and CSV (all fields). Save the result as `Jira_Board_Export.csv`. The CSV in this package is an estimated backlog prepared before Jira creation, NOT an authentic Jira export. Upload your real Jira export alongside it.

## References

- [Create a Jira space](https://support.atlassian.com/jira-software-cloud/docs/create-a-new-project/)
- [Manage team-managed board columns and statuses](https://support.atlassian.com/jira-software-cloud/docs/manage-columns-with-multiple-statuses-in-a-team-managed-project/)
- [Assign statuses and edit columns](https://support.atlassian.com/jira-software-cloud/docs/assign-statuses-and-edit-columns-in-a-team-managed-project/)
- [Enable estimation](https://support.atlassian.com/jira-software-cloud/docs/enable-estimation/)
- [Export Jira work items in CSV](https://support.atlassian.com/jira/kb/how-to-export-issues-from-jira-cloud-in-csv-format)
