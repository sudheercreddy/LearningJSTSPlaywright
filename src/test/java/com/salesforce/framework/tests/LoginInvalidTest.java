package com.salesforce.framework.tests;

import com.salesforce.framework.pages.LoginPage;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginInvalidTest {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeTest
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void loginWithInvalidCredentials() {
        try {
            loginPage.open();
            loginPage.login("invalid.user@example.com", "InvalidPassword123!", false);

            String error = loginPage.waitForLoginError();
            Assert.assertFalse(error.isBlank(), "Expected Salesforce login error text was blank.");
            Assert.assertTrue(loginPage.waitUntilLoginPageRemainsVisible(),
                    "Invalid login unexpectedly navigated away from the Salesforce login page.");
        } catch (IllegalArgumentException | IllegalStateException exception) {
            Assert.fail("Invalid Salesforce login test failed: " + exception.getMessage(), exception);
        }
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
