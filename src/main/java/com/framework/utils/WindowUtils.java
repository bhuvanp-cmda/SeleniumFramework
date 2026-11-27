package com.framework.utils;

import org.openqa.selenium.WebDriver;

import java.util.Set;

public class WindowUtils {
    private WebDriver driver;

    public WindowUtils(WebDriver driver) {
        this.driver = driver;
    }

    public String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }

    public Set<String> getAllWindowHandles() {
        return driver.getWindowHandles();
    }

    public void switchToWindow(String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    public void closeCurrentWindow() {
        driver.close();
    }
    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }


}
