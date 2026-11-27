package com.framework.pages;

import com.framework.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Set;

public class WindowPage extends BasePage {

    public WindowPage(WebDriver driver) {
        super(driver);
    }
    private static final String WINDOW_PAGE_URL =
            "https://the-internet.herokuapp.com/windows";

    private static final By NEW_WINDOW_LINK =
            By.linkText("Click Here");

    public void openWindowPage() {
        driver.get(WINDOW_PAGE_URL);
    }

    public void clickNewWindowLink() {
        clickElement(NEW_WINDOW_LINK);
    }

    public String getParentWindowHandle() {
        return windowUtils.getCurrentWindowHandle();
    }

    public void switchToChildWindow(String parentWindow) {

        Set<String> windowHandles =
                windowUtils.getAllWindowHandles();

        for (String handle : windowHandles) {

            if (!handle.equals(parentWindow)) {
                windowUtils.switchToWindow(handle);
                break;
            }
        }
    }
    public void switchToParentWindow(String parentWindow) {
        windowUtils.switchToWindow(parentWindow);
    }

    public String getCurrentWindowTitle() {
        return driver.getTitle();
    }
    public int getOpenWindowCount() {
        return windowUtils.getWindowCount();
    }
}