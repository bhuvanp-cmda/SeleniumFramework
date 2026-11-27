package com.framework.pages;

import com.framework.utils.DropdownUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {
    private static final String REMOVE_BUTTON =
            "//button[@id='remove-%s']";

    private static final By SORT_DROPDOWN =
            By.className("product_sort_container");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public void removeProduct(String productName) {

        String formattedProductName = productName
                .toLowerCase()
                .replace(" ", "-");

        By locator = By.xpath(
                String.format(REMOVE_BUTTON, formattedProductName)
        );

        clickElement(locator);
    }

    public boolean isProductRemoved(String productName) {

        String formattedProductName = productName
                .toLowerCase()
                .replace(" ", "-");

        By addToCartButton = By.id(
                "add-to-cart-" + formattedProductName
        );

        return isElementDisplayed(addToCartButton);
    }

    public void addProductToCart(String productName) {

        String formattedProductName = productName
                .toLowerCase()
                .replace(" ", "-");

        By locator = By.id(
                "add-to-cart-" + formattedProductName
        );

        clickElement(locator);
    }
    public void selectProductSortOption(String visibleText) {
        DropdownUtils dropdown =
                getDropdownUtils(SORT_DROPDOWN);

        dropdown.selectByVisibleText(visibleText);
    }
    public List<String> getAllSortOptions() {

        DropdownUtils dropdown =
                getDropdownUtils(SORT_DROPDOWN);

        List<WebElement> options = dropdown.getAllOptions();

        List<String> optionNames = new ArrayList<>();

        for (WebElement option : options) {
            optionNames.add(option.getText());
        }

        return optionNames;
    }

    public String getSelectedSortOption() {
        DropdownUtils dropdown =
                getDropdownUtils(SORT_DROPDOWN);

        return dropdown.getSelectedOption().getText();
    }

    public boolean isSortOptionAvailable(String expectedOption) {

        DropdownUtils dropdown =
                getDropdownUtils(SORT_DROPDOWN);

        List<WebElement> options = dropdown.getAllOptions();

        for (WebElement option : options) {

            if (option.getText().equals(expectedOption)) {
                return true;
            }
        }

        return false;
    }
    public boolean isSortOptionSelected(String expectedOption) {

        DropdownUtils dropdown =
                getDropdownUtils(SORT_DROPDOWN);

        String actualOption =
                dropdown.getSelectedOption().getText();

        return actualOption.equals(expectedOption);
    }
}
