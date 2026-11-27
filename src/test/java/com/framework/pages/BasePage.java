
package com.framework.pages;

import com.framework.utils.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class BasePage {

    protected WebDriver driver;
    protected WaitUtils waitUtils;

    protected JavaScriptUtils javaScriptUtils;
    protected   DropdownUtils dropdownUtils;
    protected WindowUtils windowUtils;
    protected AlertUtils alertUtils;

    protected ActionsUtils actionsUtils;
    protected FrameUtils frameUtils;

    protected UploadUtils uploadUtils;

    protected DownloadUtils downloadUtils;

    protected WebTableUtils webTableUtils;

    protected CookieUtils cookieUtils;
    protected void clickElement(By locator) {
        waitUtils.waitForElementToBeClickable(locator).click();
    }

    // Wait for element to be visible and enter text
    protected void enterText(By locator, String text) {
        WebElement element = waitUtils.waitForElementToBeVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    // Wait for element to be visible and retrieve its text
    protected String getElementText(By locator) {
        WebElement element = waitUtils.waitForElementToBeVisible(locator);
        return element.getText();
    }

    // Check whether element becomes visible
    protected boolean isElementDisplayed(By locator) {
        try {
            waitUtils.waitForElementToBeVisible(locator);
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    protected DropdownUtils getDropdownUtils(By locator) {
        WebElement dropdown =
                waitUtils.waitForElementToBeVisible(locator);

        return new DropdownUtils(dropdown);
    }

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.javaScriptUtils = new JavaScriptUtils(driver);
        this.alertUtils = new AlertUtils(driver);
        this.windowUtils = new WindowUtils(driver);
        this.actionsUtils = new ActionsUtils(driver);
        this.frameUtils= new FrameUtils(driver);
        this.uploadUtils = new UploadUtils();
        this.downloadUtils = new DownloadUtils();
        this.webTableUtils = new WebTableUtils(driver);
        this.cookieUtils = new CookieUtils(driver);
    }


}
