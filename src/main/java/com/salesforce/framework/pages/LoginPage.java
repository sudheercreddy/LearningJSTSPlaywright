package com.salesforce.framework.pages;

import java.time.Duration;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//input[@id='username']")
    private WebElement username;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement password;

    @FindBy(xpath = "//input[@id='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@id='rememberUn']")
    private WebElement rememberMe;

    @FindBy(xpath = "//div[@id='error']")
    private WebElement loginError;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        try {
            driver.get("https://login.salesforce.com/?locale=in");
            wait.until(ExpectedConditions.visibilityOf(username));
            wait.until(ExpectedConditions.visibilityOf(password));
            wait.until(ExpectedConditions.visibilityOf(loginButton));
        } catch (TimeoutException exception) {
            throw new IllegalStateException("Salesforce login page did not load.", exception);
        }
    }

    public void login(String usernameValue, String passwordValue, boolean remember) {
        if (usernameValue == null || usernameValue.isBlank()) {
            throw new IllegalArgumentException("Username must not be blank.");
        }
        if (passwordValue == null || passwordValue.isBlank()) {
            throw new IllegalArgumentException("Password must not be blank.");
        }

        try {
            wait.until(ExpectedConditions.elementToBeClickable(username)).clear();
            wait.until(ExpectedConditions.elementToBeClickable(username)).sendKeys(usernameValue);
            wait.until(ExpectedConditions.elementToBeClickable(password)).clear();
            wait.until(ExpectedConditions.elementToBeClickable(password)).sendKeys(passwordValue);

            if (remember && !rememberMe.isSelected()) {
                wait.until(ExpectedConditions.elementToBeClickable(rememberMe)).click();
            } else if (!remember && rememberMe.isSelected()) {
                wait.until(ExpectedConditions.elementToBeClickable(rememberMe)).click();
            }

            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        } catch (TimeoutException exception) {
            throw new IllegalStateException("Unable to complete Salesforce login interaction.", exception);
        }
    }

    public boolean waitForSuccessfulLogin() {
        try {
            return wait.until(driverInstance ->
                    !driverInstance.getCurrentUrl().toLowerCase().contains("login.salesforce.com"));
        } catch (TimeoutException exception) {
            return false;
        }
    }

    public String waitForLoginError() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(loginError)).getText().trim();
        } catch (TimeoutException exception) {
            throw new IllegalStateException("Salesforce login error was not displayed.", exception);
        }
    }

    public boolean waitUntilLoginPageRemainsVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(username));
            return driver.getCurrentUrl().toLowerCase().contains("login.salesforce.com");
        } catch (TimeoutException exception) {
            return false;
        }
    }
}
