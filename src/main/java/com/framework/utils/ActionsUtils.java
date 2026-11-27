package com.framework.utils;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsUtils {

    private WebDriver driver;
    private Actions actions;

    public ActionsUtils(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }

    public void mouseHover(WebElement element) {
        actions.moveToElement(element).perform();
    }

    public void rightClick(WebElement element) {
        actions.contextClick(element).perform();
    }

    public void doubleClick(WebElement element) {
        actions.doubleClick(element).perform();
    }
    public void dragAndDrop(WebElement source, WebElement target) {
        actions.dragAndDrop(source, target).perform();
    }
    public void clickAndHold(WebElement element) {
        actions.clickAndHold(element).perform();
    }

    public void release() {
        actions.release().perform();
    }

    public void keyDown(Keys key) {
        actions.keyDown(key).perform();
    }

    public void keyUp(Keys key) {
        actions.keyUp(key).perform();
    }
    public void sendKeys(CharSequence... keys) {
        actions.sendKeys(keys).perform();
    }

    public void performKeyboardShortcut(Keys modifierKey, CharSequence key) {
        actions.keyDown(modifierKey)
                .sendKeys(key)
                .keyUp(modifierKey)
                .perform();
    }
    public void selectAllText() {
        performKeyboardShortcut(Keys.COMMAND, "a");
    }

    // Copy using CTRL/CMD + C
    public void copyText() {
        performKeyboardShortcut(Keys.COMMAND, "c");
    }

    // Paste using CTRL/CMD + V
    public void pasteText() {
        performKeyboardShortcut(Keys.COMMAND, "v");
    }

    // Cut using CTRL/CMD + X
    public void cutText() {
        performKeyboardShortcut(Keys.COMMAND, "x");
    }

    // ---------------- COMBINED ACTIONS ----------------

    // Move to an element and perform a keyboard action
    public void hoverAndSendKeys(
            WebElement element,
            CharSequence... keys) {

        actions.moveToElement(element)
                .sendKeys(keys)
                .perform();
    }

    // Click an element and type text
    public void clickAndType(
            WebElement element,
            String text) {

        actions.click(element)
                .sendKeys(text)
                .perform();
    }

    // Clear an input using keyboard shortcut
    public void clearTextUsingKeyboard(WebElement element) {
        actions.click(element)
                .keyDown(Keys.COMMAND)
                .sendKeys("a")
                .keyUp(Keys.COMMAND)
                .sendKeys(Keys.BACK_SPACE)
                .perform();
    }



}
