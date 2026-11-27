
package com.framework.pages;

import com.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class TablePage extends BasePage {

    private static final String TABLE_PAGE_URL =
            "https://the-internet.herokuapp.com/tables";

    private static final By EMPLOYEE_TABLE =
            By.id("table1");

    public TablePage(WebDriver driver) {
        super(driver);
    }

    public void openTablePage() {
        driver.get(TABLE_PAGE_URL);
    }

    public int getEmployeeTableRowCount() {
        return webTableUtils.getRowCount(EMPLOYEE_TABLE);
    }

    public int getEmployeeTableColumnCount() {
        return webTableUtils.getColumnCount(EMPLOYEE_TABLE);
    }

    public String getEmployeeTableCellValue(
            int rowNumber,
            int columnNumber) {

        return webTableUtils.getCellValue(
                EMPLOYEE_TABLE,
                rowNumber,
                columnNumber
        );
    }

    public List<WebElement> getEmployeeRowByLastName(String lastName) {

        return webTableUtils.getRowByCellValue(
                EMPLOYEE_TABLE,
                lastName
        );
    }
    public List<List<String>> getAllEmployeeTableData() {

        return webTableUtils.getAllTableData(EMPLOYEE_TABLE);
    }
}
