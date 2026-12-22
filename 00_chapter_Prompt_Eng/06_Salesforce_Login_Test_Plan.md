# TP-SF-LOGIN-001 | Salesforce login test plan

**Version 1.0 · Draft for review · Execution pending**

## 1. Objective

Verify that an authorized Salesforce user can sign in with the correct password and that the same user cannot gain access with an incorrect password. The result supports a decision on these two login paths only.

## 2. Basis and scope

The Salesforce login requirements and the RICE POT QA test plan template provide the basis for this plan.

**In scope**  
The username and password fields, sign-in action, successful access to the expected Salesforce organization, and visible feedback following an incorrect password. Leave Remember Me at its initial setting in both scenarios.

**Out of scope**  
Remember Me persistence, registration, password recovery, account lockout testing, multifactor authentication (MFA), single sign-on (SSO), browser compatibility, performance, accessibility and security assessments.

## 3. Requirements, risks and coverage

| Requirement | Business risk | Scenario | Acceptance evidence |
| --- | --- | --- | --- |
| R1. Accept valid credentials | An authorized user cannot reach the intended organization | TC-01 | A signed-in user control appears and the account and organization match the expected values. |
| R2. Reject an incorrect password | An unauthorized user gains access or receives misleading feedback | TC-02 | The approved sign-in error appears, the login form remains available and the signed-in control is absent. |

## 4. Test approach

Perform system-level functional testing through the user interface. Use a fresh, signed-out browser session for each scenario. Verify that the username and password fields and sign-in button are available before submitting. Record the initial Remember Me setting without changing it.

### TC-01 — Valid credentials

1. Open the approved login page and enter the dedicated account's username and correct password.
2. Submit once. Wait for the agreed signed-in control, such as the user profile menu.
3. Confirm the displayed account and organization against the approved test data. Record the outcome, sign out and close the session.

**Pass when** the signed-in control is visible and both the account and organization match. A redirect alone is insufficient.

### TC-02 — Incorrect password

1. Start a new session and confirm that no user is signed in.
2. Enter the same approved username with a deliberately incorrect password. Submit once within the approved attempt limit.
3. Compare the displayed message with the approved localized error. Check that the form remains available and the signed-in control is absent. Close the session.

**Pass when** all three rejection checks succeed. A timeout, network error or blank page cannot establish rejection.

Repeat both scenarios after a relevant fix or login change, subject to the account's attempt limit. Retain the original and repeat results separately.

## 5. Environment, access and test data

| Item | Requirement |
| --- | --- |
| Login page | Requested URL · https://login.salesforce.com/?locale=in. The environment owner must confirm the actual test URL and organization before use. |
| Client | Record the approved browser, version, operating system and effective language. These remain open. |
| Account | Use an active, dedicated test account with access to the intended organization. Confirm the remaining failed-attempt allowance before TC-02. |
| Credentials | Retrieve the correct password through the approved secure channel. Keep passwords, session identifiers and personal details out of reports and screenshots. |
| Expected results | Agree on the signed-in control, account and organization identifiers, localized error and observation time limit before execution. |
| Records | Use the team's approved results log, defect tracker and restricted evidence location. |

## 6. Entry and exit criteria

**Start when** the environment owner authorizes testing, the page is reachable, the account is ready, and all client, data and expected-result details in section 5 are confirmed.

**Proposed acceptance criteria**  
Both scenarios must pass on the target release with evidence attached. No unresolved defect may prevent authorized access or allow access with an incorrect password. A blocked, skipped or unexecuted scenario leaves acceptance pending.

## 7. Responsibilities and schedule

| Stage | Proposed owner | Completion point |
| --- | --- | --- |
| Preparation | Environment owner and QA lead | Confirm access, data, expected outcomes and test window. |
| Execution | QA tester | Run both scenarios and record evidence during the approved window. |
| Triage and retest | Application owner and QA tester | Review failures, verify fixes and repeat affected checks. |
| Acceptance | QA lead and business owner | Review the summary and record the decision. |

Named owners, effort estimates and dates remain open until access and the test window are confirmed.

## 8. Defect management and reporting

Record the scenario ID, release, environment, timestamp, steps, expected and actual behavior, impact and sanitized evidence. Link each defect to its result. The QA lead and application owner agree on severity and disposition.

Escalate unexpected access immediately. Report a confirmed inability to sign in with valid credentials as a high-priority issue. At the end of each run, report counts for passed, failed, blocked and unexecuted scenarios, plus open defects and the acceptance recommendation.

## 9. Dependencies and open questions

- Which organization, login URL and browser configuration are approved?
- Which visible control confirms authentication, and how will the tester verify the organization?
- What error is expected in the selected language, and how long should the tester wait?
- Does the account require MFA or SSO, and how many failed attempts are permitted?

An existing session can create a false pass. A locked account can obscure the reason for rejection. Confirm the starting state and account status before interpreting either result.

## 10. Suspension and resumption

Stop the affected scenario if the environment becomes unavailable, an unexpected challenge appears, the account is locked or the attempt allowance is uncertain. Record the blocker. Resume in a fresh session once the owner confirms readiness.

If an incorrect password grants access, mark TC-02 failed, stop testing, sign out without exploring account data and notify the designated incident contact immediately. Resume only after the owner authorizes a retest.

## 11. Deliverables and approval

Provide the reviewed plan, a result for each scenario with sanitized evidence, linked defects and retest results, and a final summary. The QA lead records the recommendation. The business owner records the acceptance decision, date and any remaining risks.

**Current decision pending.** No execution results are claimed.
