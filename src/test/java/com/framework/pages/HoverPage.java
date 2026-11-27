package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HoverPage extends  BasePage {

    private static final String HOVER_PAGE_URL =
            "https://the-internet.herokuapp.com/hovers";

    private static final By FIRST_PROFILE_IMAGE =
            By.xpath("(//div[@class='figure']//img)[1]");



    private static final By FIRST_PROFILE_CAPTION =
            By.xpath("(//div[@class='figure']//h5)[1]");
    public HoverPage(WebDriver driver) {
        super(driver);
    }

    public void openHoverPage() {
        driver.get(HOVER_PAGE_URL);
    }

    public void hoverOverFirstProfile() {
        WebElement profileImage =
                waitUtils.waitForElementToBeVisible(FIRST_PROFILE_IMAGE);

        actionsUtils.mouseHover(profileImage);
    }

    public String getFirstProfileCaption() {
        WebElement caption =
                waitUtils.waitForElementToBeVisible(FIRST_PROFILE_CAPTION);

        return caption.getText();
    }
    public void rightClickFirstProfile() {
        WebElement profileImage =
                waitUtils.waitForElementToBeVisible(FIRST_PROFILE_IMAGE);

        actionsUtils.rightClick(profileImage);
    }

    public void doubleClickFirstProfile() {
        WebElement profileImage =
                waitUtils.waitForElementToBeVisible(FIRST_PROFILE_IMAGE);

        actionsUtils.doubleClick(profileImage);
    }
}
