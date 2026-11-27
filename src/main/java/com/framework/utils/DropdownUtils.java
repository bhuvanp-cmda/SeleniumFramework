package com.framework.utils;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropdownUtils {

    private final Select select;
    public DropdownUtils(WebElement element) {

        this.select = new Select(element);
    }

    public void selectByVisibleText(String visibleText) {
        select.selectByVisibleText(visibleText);
    }

    public void selectByValue(String value) {
        select.selectByValue(value);
    }
    public void selectByIndex(int index) {
        select.selectByIndex(index);
    }

    public List<WebElement> getAllOptions() {
        return select.getOptions();
    }

    public WebElement getSelectedOption() {
        return select.getFirstSelectedOption();
    }
    public boolean isMultiple() {
        return select.isMultiple();
    }
}