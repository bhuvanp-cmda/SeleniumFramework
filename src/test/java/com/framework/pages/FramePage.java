
package com.framework.pages;

import com.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FramePage extends BasePage {

    private static final String FRAME_PAGE_URL =
            "https://the-internet.herokuapp.com/iframe";

    private static final By EDITOR_FRAME =
            By.id("mce_0_ifr");

    private static final By EDITOR_BODY =
            By.id("tinymce");

    private static final By EDITOR_LOADING =
            By.cssSelector(".tox-throbber");

    public FramePage(WebDriver driver) {
        super(driver);
    }

    public void openFramePage() {
        driver.get(FRAME_PAGE_URL);
    }

    public void switchToEditorFrame() {
        frameUtils.switchToFrame(EDITOR_FRAME);
    }

    public String getEditorText() {
        WebElement editor =
                waitUtils.waitForElementToBeVisible(EDITOR_BODY);

        return editor.getText();
    }

    public void enterEditorText(String text) {

        // Wait until the editor loading overlay disappears
        waitUtils.waitForElementToDisappear(EDITOR_LOADING);

        // Wait until the editor body is visible
        WebElement editor =
                waitUtils.waitForElementToBeVisible(EDITOR_BODY);

        // Focus the editor
        editor.click();

        // Select existing content on Mac
        editor.sendKeys(Keys.COMMAND, "a");

        // Enter new text
        editor.sendKeys(text);
    }

    public void switchToMainPage() {
        frameUtils.switchToDefaultContent();
    }
}
