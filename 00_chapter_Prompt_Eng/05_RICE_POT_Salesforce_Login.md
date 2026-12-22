# Salesforce login automation with Selenium and TestNG

Copy the prompt below to guide a review and update of the existing `Selenium_Framework` project. It covers two login scenarios. The example locators still need verification.

---

## R — Role

Act as a senior QA automation engineer with 15+ years of experience in CRM testing, Java, Selenium WebDriver, Maven and TestNG. Explain design decisions to a QA engineer learning automation.

## I — Instructions

1. Inspect the existing Maven project. List the files you propose to change, the purpose of each change and the checks you can run. If the project is unavailable, ask for its files.
2. Ask one question at a time about missing inputs that affect implementation. Start by confirming the approved test environment. Request configuration names or sanitized evidence only. Keep credentials out of chat.
3. Present the plan for approval. After approval, explain each step and pause for confirmation before moving from page design to tests and then verification.
4. Put reusable browser actions and explicit waits in the page object. Keep assertions in the tests. Validate configuration in `@BeforeTest`, start a fresh browser in `@BeforeMethod` and quit it in `@AfterMethod(alwaysRun = true)` if it was created.
5. Preserve the original cause of failures. Propagate exceptions or handle specific exceptions with useful, credential-free context. Never treat a timeout as proof that login failed correctly.
6. Review the suite configuration and compile the tests. Run live tests only against the approved environment with dedicated test data. Report passed, failed, skipped and unexecuted checks separately.

## C — Context

The requested Salesforce entry point is `https://login.salesforce.com/?locale=in`. Confirm the approved test URL before use. The reported page includes username, password, Remember Me and a submit button. Page variants may exist.

| Scenario | Action | Required evidence |
| --- | --- | --- |
| Valid login | Submit the dedicated test account's valid credentials once. | A confirmed element visible only to authenticated users appears. A URL change alone is insufficient. |
| Invalid login | Submit an approved test username with an incorrect password once. | The expected authentication error appears, the login form remains visible and the authenticated element is absent. |

Confirm the browser, operating system, account prerequisites, lockout limits, authenticated element and localized error signal. Ask for sanitized HTML if necessary. If MFA or SSO intervenes, report the scenario as blocked and stop that flow.

## E — Example

Use this pattern to initialize the page. The XPath values come from the original prompt. Verify each against the approved page before relying on it.

```java
@FindBy(xpath = "//input[@id='username']")
private WebElement username;

@FindBy(xpath = "//input[@id='password']")
private WebElement password;

@FindBy(xpath = "//input[@id='Login']")
private WebElement loginButton;

public LoginPage(WebDriver driver) {
    PageFactory.initElements(driver, this);
}
```

The reusable login action should wait for visible fields, clear and populate them, wait for a clickable submit button and click once. Each test then waits for its own expected outcome.

## P — Parameters

- Follow the existing Maven dependency versions where compatible. Explain any proposed version change before editing.
- Use PageFactory, constructor initialization, XPath-only locators and `WebDriverWait`. Avoid CSS selectors, fixed sleeps and source-code comments.
- Read valid credentials from `SALESFORCE_TEST_USERNAME` and `SALESFORCE_TEST_PASSWORD`. Agree on a separate environment variable for the invalid password. Skip affected tests explicitly when required data is missing.
- Keep exactly one page object and two TestNG scripts with one `@Test` each. Leave Remember Me at its default. Persistence, password reset, registration and MFA/SSO testing are outside these two cases.

## O — Output

Use these existing paths relative to `Selenium_Framework/`.

```text
pom.xml
testng.xml
src/main/java/com/salesforce/framework/pages/LoginPage.java
src/test/java/com/salesforce/framework/tests/LoginValidTest.java
src/test/java/com/salesforce/framework/tests/LoginInvalidTest.java
```

During the guided review, explain how to configure the environment and run the suite. Record what was verified and what remains blocked. Obtain approval for any additional support file.

In the final response, provide only the approved project tree and complete file contents labeled by path.

## T — Tone

Use concise technical language. Explain each decision in terms of the failure it prevents or the behavior it verifies.
