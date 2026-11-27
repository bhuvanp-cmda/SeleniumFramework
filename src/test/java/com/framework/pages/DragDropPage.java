package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DragDropPage extends BasePage {

    public DragDropPage(WebDriver driver) {
        super(driver);
    }

    private static final String DRAG_DROP_URL =
            "https://the-internet.herokuapp.com/drag_and_drop";

    private static final By SOURCE_ELEMENT =
            By.id("column-a");

    private static final By TARGET_ELEMENT =
            By.id("column-b");

    private static final By FIRST_COLUMN_HEADER =
            By.cssSelector("#column-a header");

    public void openDragDropPage() {
        driver.get(DRAG_DROP_URL);
    }
    public void dragFirstElementToSecond() {
        WebElement source =
                waitUtils.waitForElementToBeVisible(SOURCE_ELEMENT);

        WebElement target =
                waitUtils.waitForElementToBeVisible(TARGET_ELEMENT);

        actionsUtils.dragAndDrop(source, target);
    }

    public String getFirstColumnText() {
        WebElement firstColumn =
                waitUtils.waitForElementToBeVisible(FIRST_COLUMN_HEADER);

        return firstColumn.getText();
    }
}
