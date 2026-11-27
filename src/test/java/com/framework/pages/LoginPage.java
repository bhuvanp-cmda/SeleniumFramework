
package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage{


    // Locators
    private static final By USERNAME_FIELD  = By.id("user-name");
    private static final By PASSWORD_FIELD  = By.id("password");
    private static final By LOGIN_BUTTON  = By.id("login-button");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");


    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }


    // Enter username
    public void enterUsername(String username) {
        enterText(USERNAME_FIELD, username);
    }

    // Enter password
    public void enterPassword(String password) {
        enterText(PASSWORD_FIELD, password);
    }

    // Click login button
    public void clickLoginButton() {
        clickElement(LOGIN_BUTTON);
    }

    // Get error message
    public String getErrorMessage() {
        return getElementText(ERROR_MESSAGE);
    }

    // Get current URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void highlightLoginButton() {
        WebElement loginButton =
                waitUtils.waitForElementToBeVisible(LOGIN_BUTTON);

        javaScriptUtils.highlightElement(loginButton);
    }

    public void scrollToLoginButton() {
        WebElement loginButton =
                waitUtils.waitForElementToBeVisible(LOGIN_BUTTON);

        javaScriptUtils.scrollToElement(loginButton);
    }

    public void scrollToBottom() {
        javaScriptUtils.scrollToBottom();
    }
    public void clickLoginButtonUsingJS() {
        WebElement loginButton =
                waitUtils.waitForElementToBeVisible(LOGIN_BUTTON);

        javaScriptUtils.clickElementUsingJS(loginButton);
    }
}
