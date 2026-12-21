package com.salesforce.framework.tests;

import com.salesforce.framework.pages.LoginPage;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginValidTest {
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
    public void loginWithValidCredentials() {
        String username = System.getenv("SALESFORCE_TEST_USERNAME");
        String password = System.getenv("SALESFORCE_TEST_PASSWORD");

        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new SkipException("Set SALESFORCE_TEST_USERNAME and SALESFORCE_TEST_PASSWORD to run this test.");
        }

        try {
            loginPage.open();
            loginPage.login(username, password, true);
            Assert.assertTrue(loginPage.waitForSuccessfulLogin(),
                    "User was not redirected after successful Salesforce login.");
        } catch (IllegalArgumentException | IllegalStateException exception) {
            Assert.fail("Valid Salesforce login test failed: " + exception.getMessage(), exception);
        }
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
