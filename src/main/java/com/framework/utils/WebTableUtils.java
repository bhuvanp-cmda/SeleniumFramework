
package com.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WebTableUtils {

    private final WebDriver driver;

    public WebTableUtils(WebDriver driver) {
        this.driver = driver;
    }

    // Get all rows from a table body
    public List<WebElement> getRows(By tableLocator) {

        WebElement table = driver.findElement(tableLocator);

        return table.findElements(
                By.cssSelector("tbody tr")
        );
    }

    // Get the number of rows
    public int getRowCount(By tableLocator) {

        return getRows(tableLocator).size();
    }

    // Get the number of columns in the first row
    public int getColumnCount(By tableLocator) {

        List<WebElement> rows = getRows(tableLocator);

        if (rows.isEmpty()) {
            return 0;
        }

        return rows.get(0).findElements(
                By.cssSelector("th, td")
        ).size();
    }

    public String getCellValue(
            By tableLocator,
            int rowNumber,
            int columnNumber) {

        List<WebElement> rows = getRows(tableLocator);

        WebElement row = rows.get(rowNumber - 1);

        List<WebElement> cells = row.findElements(
                By.cssSelector("th, td")
        );

        return cells.get(columnNumber - 1).getText();
    }

    public List<WebElement> getRowByCellValue(
            By tableLocator,
            String searchValue) {

        List<WebElement> rows = getRows(tableLocator);

        for (WebElement row : rows) {

            List<WebElement> cells = row.findElements(
                    By.cssSelector("th, td")
            );

            for (WebElement cell : cells) {

                String cellValue = cell.getText().trim();


                if (cellValue.equals(searchValue)) {


                    return cells;
                }
            }
        }

        return Collections.emptyList();
    }

    public List<List<String>> getAllTableData(By tableLocator) {

        List<List<String>> tableData = new ArrayList<>();

        List<WebElement> rows = getRows(tableLocator);

        for (WebElement row : rows) {

            List<String> rowData = new ArrayList<>();

            List<WebElement> cells = row.findElements(
                    By.cssSelector("th, td")
            );

            for (WebElement cell : cells) {

                rowData.add(cell.getText().trim());
            }

            tableData.add(rowData);
        }

        return tableData;
    }
}
