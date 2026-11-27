
package com.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FrameUtils {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public FrameUtils(WebDriver driver) {
        this.driver = driver;

        int waitTime = Integer.parseInt(
                ConfigReader.getProperty("explicitWait")
        );

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(waitTime)
        );
    }

    // Switch to frame using index
    public void switchToFrame(int index) {
        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(index)
        );
    }

    // Switch to frame using name or ID
    public void switchToFrame(String nameOrId) {
        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(nameOrId)
        );
    }

    // Switch to frame using locator
    public void switchToFrame(By locator) {
        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator)
        );
    }

    // Switch to frame using WebElement
    public void switchToFrame(WebElement frameElement) {
        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement)
        );
    }

    // Return to the immediate parent frame
    public void switchToParentFrame() {
        driver.switchTo().parentFrame();
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }
    // Return to the main webpage
}
