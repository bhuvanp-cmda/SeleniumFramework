package com.framework.utils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class AlertUtils {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AlertUtils(WebDriver driver) {
        this.driver = driver;

        int waitTime = Integer.parseInt(
                ConfigReader.getProperty("explicitWait")
        );

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(waitTime)
        );
    }

    public void acceptAlert() {
        Alert alert = waitForAlert();
        alert.accept();
    }

    public void dismissAlert() {
        Alert alert = waitForAlert();
        alert.dismiss();
    }

    public String getAlertText() {
        Alert alert = waitForAlert();
        return alert.getText();
    }
    public void enterTextInAlert(String text) {
        Alert alert = waitForAlert();
        alert.sendKeys(text);
    }

    private Alert waitForAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }

}