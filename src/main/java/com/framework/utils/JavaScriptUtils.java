package com.framework.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptUtils {

    private final JavascriptExecutor js;
    public JavaScriptUtils(WebDriver driver) {
        this.js = (JavascriptExecutor) driver;
    }

    public void scrollToBottom() {
        js.executeScript(
                "window.scrollTo(0, document.body.scrollHeight);"
        );
    }
    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView(true);",element);
    }
    public void clickElementUsingJS(WebElement element) {
        js.executeScript(
                "arguments[0].click();",
                element
        );
    }
    public void highlightElement(WebElement element) {
        js.executeScript(
                "arguments[0].style.border='3px solid red';",
                element
        );
    }
}