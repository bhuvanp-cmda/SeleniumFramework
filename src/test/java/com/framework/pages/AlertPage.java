package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {

    private static final String ALERTS_URL =
            "https://the-internet.herokuapp.com/javascript_alerts";

    private static final By JS_ALERT_BUTTON =
            By.xpath("//button[text()='Click for JS Alert']");

    private static final By JS_CONFIRM_BUTTON =
            By.xpath("//button[text()='Click for JS Confirm']");

    private static final By JS_PROMPT_BUTTON =
            By.xpath("//button[text()='Click for JS Prompt']");

    private static final By RESULT_TEXT =
            By.id("result");

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public void openAlertsPage() {
        driver.get(ALERTS_URL);
    }

    public void clickJsAlert() {
        clickElement(JS_ALERT_BUTTON);
    }

    public void clickJsConfirm() {
        clickElement(JS_CONFIRM_BUTTON);
    }

    public void clickJsPrompt() {
        clickElement(JS_PROMPT_BUTTON);
    }

    public String getAlertMessage() {
        return alertUtils.getAlertText();
    }

    public void acceptAlert() {
        alertUtils.acceptAlert();
    }

    public void dismissAlert() {
        alertUtils.dismissAlert();
    }

    public void enterPromptText(String text) {
        alertUtils.enterTextInAlert(text);
    }
    public String getResultText() {
        return getElementText(RESULT_TEXT);
    }
}