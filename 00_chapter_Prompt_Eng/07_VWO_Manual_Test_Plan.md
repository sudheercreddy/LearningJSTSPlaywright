# VWO manual functional test plan

## 1. Test plan ID and title

| Field | Value |
| --- | --- |
| Plan | VWO-TP-007 · VWO manual functional testing |
| Version | 1.0 |
| Status | Planned. PRD approval evidence and execution results are pending. |
| Target | MC2 · Google Chrome only |
| Duration | 10 working days |
| Team | 1 QA Lead and 3 QA Engineers |
| System of record | Jira for test cases, results, defects and reports |

## 2. Objectives and references

Determine whether a VWO user can create and publish experiment variations, observe the intended visitor experience, and use the resulting interaction data and reports to make a decision. Trace each finding to a requirement and a reproducible set of observations.

The product baseline is *Product Requirements Document (PRD) VWO.com.pdf*, prepared by Pramod Dutta on January 7, 2026, particularly sections 4 and 6. The plan follows [RICE POT Generic QA Template, Profile B](./04_RICE_POT_Generic_QA_Template.md#profile-b--test-plan). The agreed scope and completion criteria govern this cycle. Detailed checks below are proposed ways to verify the PRD.

## 3. In scope and out of scope

**In scope** — Manual functional testing of FR1, FR2, FR3, FR4 and FR6 in MC2 using Chrome. Follow data between these features, from experiment setup through visitor activity to reporting.

**Out of scope** — Audience targeting (FR5), personalization (FR7), external connectors (FR8), collaboration and workflow management (FR9), other browsers, automation and nonfunctional assessments. Checking whether new data appears in reports is in scope. Measuring throughput, latency under load or uptime is excluded.

## 4. Requirements and test coverage matrix

Create separate Jira cases for independently executable checks. Use the references below in each case and link defects to the affected execution. Confirm product-specific expectations with the product owner before judging ambiguous results.

| ID and capability | Business risk | Planned manual checks | Evidence of success |
| --- | --- | --- | --- |
| FR1 · A/B, split URL and multivariate testing | Visitors see the wrong experience or outcomes are attributed to the wrong variation. | Run each experiment type separately. Compare control and variation content, split destinations and configured combinations. Try an incomplete setup. | Each observed experience matches its assigned variation. Results identify the correct experiment. Required omissions prevent publication as specified. |
| FR2 · SmartStats | A misleading result drives the wrong business decision. | Compare a product-approved reference experiment with displayed Bayesian results. Check a sparse-data example and a known-result example for the same goal and date range. | Displayed values, rounding and decision labels agree with approved examples. Record any result without a reference as blocked. |
| FR3 · Visual and code editors | A saved change disappears or affects the control. | In separate variations, change a heading visually and apply an approved style change through the code editor. Save, reopen, preview and compare with the control. | Both changes persist and appear in their intended variations. The control remains unchanged. |
| FR4 · Heatmaps and session recordings | Missing or inaccurate interaction evidence misleads analysts. | On a capture-enabled test page, click two named elements and scroll to a known section. Locate the eligible recording and corresponding heatmap. | Replay shows the actions in order. Heatmap activity corresponds to the selected elements and page. |
| FR6 · Real-time reporting and dashboards | Stale or miscounted conversions distort results. | Record baseline counts, perform known visits with and without conversions, then refresh and change the reporting period. | Counts reconcile with eligible events under the agreed counting rules. Filters include and exclude the expected activity. |

**Proposed end-to-end check** — Create a distinct variation in FR3 and publish it through FR1 on an isolated test page. Record the variation, session time and goal action in Jira. Compare eligible interactions with FR4 and reconcile the goal count in FR6. Verify that FR2 uses the same experiment, goal and date range. Use the approved FR2 reference dataset for numerical checks because a few manual visits cannot establish a statistical outcome.

## 5. Test approach, levels and types

Test at the system level through the user interface and at the integration level across the selected modules. Use a fresh browser profile when a scenario requires a new visitor. Preserve the same profile when following one visitor across steps.

| Type | When and how |
| --- | --- |
| Smoke | On each new build, open the workspace, load an experiment, preview a variation and open a report. Identify which paths can proceed. |
| Sanity | After a targeted change, check the affected function and its nearest dependent feature. |
| Functional | Execute the matrix using normal, incomplete and boundary data where applicable. Compare actual and expected results in Jira. |
| Integration | Follow one identifiable experiment through the end-to-end check in section 4. |
| Regression | Rerun affected cases and core experiment-to-report paths after fixes. Record results against the new build. |
| Exploratory | Investigate unsaved edits, repeated navigation and filter changes. Record the charter, observations and reproducible findings in Jira. |

## 6. Environment, tools, access and test data

- **MC2** — Record the confirmed URL, build, workspace, Chrome version, operating system and reporting time zone in Jira. The PRD's public product URL does not identify MC2.
- **Access** — Arrange test accounts with permissions to create, preview, publish and stop test experiments, inspect recordings and view reports. Use a dedicated test page isolated from live visitors.
- **Data** — Label experiments by cycle and requirement. Prepare a control, distinct variations, two split destinations, multivariate combinations, a conversion goal, eligible capture sessions and SmartStats reference examples.
- **Evidence** — Record starting counts, action times, expected totals and actual totals. Use synthetic data and redact identifiers from screenshots. Keep credentials out of Jira.
- **Cleanup** — Stop test experiments, restore the test page and retain the evidence required for defect review before removing test data.

## 7. Entry and exit criteria

**Sole entry criterion** — The PRD has been reviewed and approved. The QA Lead records the approval reference in Jira. Environmental or data issues block only the work they affect.

**All five exit criteria must be met.**

| Criterion | Measurement |
| --- | --- |
| 100% execution | Every planned case has a completed Pass or Fail result for the assessed release. Blocked and unexecuted cases prevent completion. |
| At least 95% passed | Divide passed cases by all executed cases and multiply by 100. Compare the unrounded value with 95%. |
| Zero open Critical or High defects | Verify the Jira defect list, including reopened issues and fixes awaiting verification. |
| 100% Must-priority coverage | All five requirements have linked, completed evidence for their planned checks, including all three FR1 experiment types. |
| Approved test summary | Prepare the final summary in Jira and record the approver and approval date. |

Use the latest applicable result per case, retaining prior attempts. Record changes to the planned case list and their rationale. With zero executions, report the pass rate as unavailable. If any criterion remains unmet on Day 10, report the gap and remaining work.

## 8. Roles, responsibilities, estimates and schedule

The agreed team and duration provide up to 40 person-days at full availability, including 10 lead days. The allocation below is proposed. Confirm capacity and case estimates after reviewing the backlog.

| Role | Proposed responsibility |
| --- | --- |
| QA Lead | Own the Jira case list, review coverage, coordinate triage, report daily and prepare the final recommendation. |
| QA Engineer 1 | Cover FR1 and FR3, including control comparisons and experiment setup. |
| QA Engineer 2 | Cover FR2 and FR6, including reference results and count reconciliation. |
| QA Engineer 3 | Cover FR4, coordinate the integration path and lead exploratory sessions. |

| Working days | Proposed activities | Output |
| --- | --- | --- |
| 1–2 | Record PRD approval, map cases, prepare data, start capture and run smoke checks. | Jira baseline and initial blockers |
| 3–5 | Execute functional checks across the five requirements. Triage findings daily. | First-pass results and linked defects |
| 6–7 | Complete cross-module checks, reconcile data and explore edge cases. | Integration evidence and coverage gaps |
| 8–9 | Verify fixes, run sanity and regression checks and revisit blocked cases. | Updated outcomes and residual risks |
| 10 | Reconcile metrics, review outstanding defects and present the summary for approval. | Exit decision or documented outstanding work |

## 9. Defect management and reporting

Log each defect in Jira with requirement and case references, build, browser version, preconditions, reproducible steps, expected and actual behavior, impact, severity and sanitized evidence. Link duplicates to the original issue.

| Severity | Impact | Example |
| --- | --- | --- |
| Critical | Application failure, data loss or complete testing blockage | Saved experiments disappear across the workspace. |
| High | Major function fails without a practical workaround | A valid experiment cannot be published. |
| Medium | Function is impaired but a workaround exists | A report filter applies only after reopening the report. |
| Low | Minor presentation issue | A dashboard label is misaligned but readable. |

Escalate Critical issues immediately. The QA Lead reviews new findings daily with the responsible team, confirms severity and assigns an owner. QA verifies each fix on the identified build, then closes or reopens the issue with evidence.

**Daily Jira update** — Record date, build, planned total, passed, failed, blocked, unexecuted, pass rate, requirements covered out of five, unresolved defects by severity, blockers with owners and next-day priorities. Flag any threat to Day 10 completion.

## 10. Risks, dependencies, assumptions and open questions

| Risk or dependency | Proposed response | Owner to confirm |
| --- | --- | --- |
| MC2 details or permissions are missing. | Confirm URL, release build, test page, account permissions and Chrome version. | QA Lead |
| SmartStats acceptance values are unavailable. | Obtain approved datasets, expected labels and rounding tolerances. Keep unsupported comparisons blocked. | QA Engineer 2 |
| Sampling or processing delays obscure results. | Confirm capture eligibility, sampling settings, counting rules, time zone and expected update window. | QA Engineers 2 and 3 |
| Shared activity contaminates counts. | Isolate experiments and record baseline values before each run. | QA Engineer 1 |
| Fixes arrive too late for regression. | Report affected coverage and remaining effort daily. Preserve the agreed exit thresholds. | QA Lead |

Exact dates, named team members, Jira project, PRD approval reference and final approver remain to be confirmed.

## 11. Suspension and resumption criteria

Pause affected checks when MC2 is unavailable, access fails, reference data is unreliable or an issue prevents a meaningful result. Suspend the entire cycle if no planned path can proceed or testing risks data loss. Record the blocker, affected cases, owner and last reliable result in Jira.

Resume when the owner confirms recovery and QA verifies the affected path with a smoke check. Restore a known data baseline, repeat interrupted cases and rerun any checks whose earlier evidence was compromised.

## 12. Test deliverables and approval

Maintain the test cases, requirement links, execution evidence, defect history, exploratory notes and daily reports in Jira. The QA Lead prepares the final summary with actual results against each exit criterion, remaining defects, residual risks and a recommendation.

| Decision | Evidence | Current status |
| --- | --- | --- |
| Entry | PRD review and approval reference | Awaiting confirmation |
| Test completion | Jira results and assessment of all five exit criteria | Pending execution |
| Final approval | Named approver, decision, date and Jira reference | Pending |
