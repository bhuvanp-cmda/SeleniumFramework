
package com.framework.stepdefinitions;

import com.framework.context.ScenarioContext;
import com.framework.pages.*;
import com.framework.utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;


import org.openqa.selenium.WebDriver;
import org.junit.jupiter.api.Assertions;
import com.framework.utils.LoggerUtil;
import org.apache.logging.log4j.Logger;
import com.framework.utils.TestDataReader;
import com.framework.pages.DownloadPage;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.util.List;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private final ScenarioContext scenarioContext;
    private static final Logger logger =
            LoggerUtil.getLogger(LoginSteps.class);
    private String parentWindow;

    private HoverPage hoverPage;

    private DragDropPage dragDropPage;

    private FramePage framePage;

    private UploadPage uploadPage;
    private DownloadPage downloadPage;
    private String downloadedFileName;
    private File downloadedFile;

    private TablePage tablePage;
    private CookiePage cookiePage;
    public LoginSteps(ScenarioContext scenarioContext) {

        this.scenarioContext = scenarioContext;
    }

    // Step 1: Open SauceDemo login page
    @Given("user is on the SauceDemo login page")
    public void userIsOnLoginPage() {

        driver = scenarioContext.getDriver();

        loginPage = new LoginPage(driver);

        logger.info("SauceDemo login page opened");
    }

    // Step 2: Enter username
    @When("user enters username {string}")
    public void enterUsername(String username) {

        loginPage.enterUsername(username);

        logger.info("Username entered");
    }

    // Step 3: Enter password
    @And("user enters password {string}")
    public void enterPassword(String password) {

        loginPage.enterPassword(password);

        logger.info("Password entered");
    }

    // Step 4: Click login
    @And("user clicks the login button")
    public void clickLoginButton() {

        loginPage.clickLoginButton();

        logger.info("Login button clicked");
    }

    // Step 5: Verify successful login
    @Then("user should be redirected to the inventory page")
    public void verifyInventoryPage() {

        String currentUrl = loginPage.getCurrentUrl();

        Assertions.assertTrue(
//                currentUrl.contains("this-page-does-not-exist"),
                currentUrl.contains("inventory.html"),
                "User was not redirected to inventory page"
        );

    }

    // Step 6: Verify invalid login error

    @Then("user should see an authentication error {string}")
    public void verifyAuthenticationError(String expectedError) {

        String actualError = loginPage.getErrorMessage();

        Assertions.assertTrue(
                actualError.contains(expectedError),
                "Expected error: " + expectedError
                        + " but actual error was: " + actualError
        );
    }


    // Step 7: Verify empty username error
    @Then("user should see a username required error")
    public void verifyUsernameRequiredError() {

        String errorMessage = loginPage.getErrorMessage();

        Assertions.assertTrue(
                errorMessage.contains("Username is required"),
                "Username required error was not displayed"
        );
    }
    @Given("user is logged in with valid credentials")
    public void userIsLoggedInWithValidCredentials() {
        String username = TestDataReader.getProperty("validUsername");
        String password = TestDataReader.getProperty("validPassword");

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);

        loginPage.clickLoginButton();

        logger.info("User logged in with valid credentials");
    }
    @When("user removes the product {string}")
    public void userRemovesTheProduct(String productName) {

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.removeProduct(productName);

        logger.info("Product removed: " + productName);
    }

    @Then("the product should be removed from the inventory")
    public void productShouldBeRemovedFromInventory() {

        InventoryPage inventoryPage = new InventoryPage(driver);

        boolean isRemoved = inventoryPage.isProductRemoved(
                "Sauce Labs Backpack"
        );

        Assertions.assertTrue(
                isRemoved,
                "Product was not removed from inventory"
        );

        logger.info("Product removal verified successfully");
    }

    @When("user adds the product {string} to the cart")
    public void userAddsProductToCart(String productName) {

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.addProductToCart(productName);

        logger.info("Product added to cart: " + productName);
    }

    @When("user highlights the login button")
    public void userHighlightsLoginButton() {
        loginPage.highlightLoginButton();
        logger.info("Login button highlighted using JavaScript");
    }
    @When("user scrolls to the login button")
    public void userScrollsToLoginButton() {
        loginPage.scrollToLoginButton();
        logger.info("Scrolled to login button using JavaScript");
    }
    @When("user scrolls to the bottom of the page")
    public void userScrollsToBottom() {
        loginPage.scrollToBottom();
        logger.info("Scrolled to bottom of page using JavaScript");
    }

    @When("user clicks the login button using JavaScript")
    public void userClicksLoginButtonUsingJS() {
        loginPage.clickLoginButtonUsingJS();
        logger.info("Login button clicked using JavaScript");
    }

    @When("user sorts products by {string}")
    public void userSortsProductsBy(String sortOption) {
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.selectProductSortOption(sortOption);

        logger.info("Products sorted by: " + sortOption);
    }
    @Then("the selected sorting option should be {string}")
    public void verifySelectedSortingOption(String expectedOption) {
        InventoryPage inventoryPage = new InventoryPage(driver);

        String actualOption = inventoryPage.getSelectedSortOption();

        Assertions.assertEquals(expectedOption, actualOption);

        logger.info("Sorting option verified: " + actualOption);
    }

    @Then("the sorting option {string} should be available")
    public void verifySortingOptionAvailable(String option) {

        InventoryPage inventoryPage = new InventoryPage(driver);

        boolean isAvailable =
                inventoryPage.isSortOptionAvailable(option);

        Assertions.assertTrue(
                isAvailable,
                "Sorting option not found: " + option
        );

        logger.info("Sorting option is available: " + option);
    }

    @Then("the sorting option {string} should be selected")
    public void verifySortingOptionIsSelected(String expectedOption) {

        InventoryPage inventoryPage = new InventoryPage(driver);

        boolean isSelected =
                inventoryPage.isSortOptionSelected(expectedOption);

        Assertions.assertTrue(
                isSelected,
                "Expected sorting option was not selected: " + expectedOption
        );

        logger.info("Sorting option selection verified: " + expectedOption);
    }
    @Given("user opens the JavaScript alerts page")
    public void userOpensJavaScriptAlertsPage() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.openAlertsPage();

        logger.info("JavaScript alerts page opened");
    }

    @When("user clicks the JS alert button")
    public void userClicksJsAlertButton() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.clickJsAlert();

        logger.info("JS Alert button clicked");
    }
    @When("user accepts the JavaScript alert")
    public void userAcceptsJavaScriptAlert() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.acceptAlert();

        logger.info("JavaScript alert accepted");
    }

    @Then("user should see the alert result {string}")
    public void userShouldSeeAlertResult(String expectedResult) {

        AlertPage alertPage = new AlertPage(driver);

        String actualResult = alertPage.getResultText();

        Assertions.assertEquals(
                expectedResult,
                actualResult,
                "Alert result message does not match"
        );

        logger.info("Alert result verified: " + actualResult);
    }

    @When("user clicks the JS confirm button")
    public void userClicksJsConfirmButton() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.clickJsConfirm();

        logger.info("JS Confirm button clicked");
    }
    @When("user dismisses the JavaScript confirmation")
    public void userDismissesJavaScriptConfirmation() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.dismissAlert();

        logger.info("JavaScript confirmation dismissed");
    }
    @When("user clicks the JS prompt button")
    public void userClicksJsPromptButton() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.clickJsPrompt();

        logger.info("JS Prompt button clicked");
    }
    @When("user enters {string} into the JavaScript prompt")
    public void userEntersTextIntoJavaScriptPrompt(String text) {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.enterPromptText(text);

        logger.info("Text entered into JavaScript prompt: " + text);
    }
    @When("user accepts the JavaScript prompt")
    public void userAcceptsJavaScriptPrompt() {

        AlertPage alertPage = new AlertPage(driver);

        alertPage.acceptAlert();

        logger.info("JavaScript prompt accepted");
    }

    @Given("user opens the windows practice page")
    public void userOpensWindowsPracticePage() {

        WindowPage windowPage = new WindowPage(driver);

        windowPage.openWindowPage();

        logger.info("Windows practice page opened");
    }

    @When("user captures the parent window handle")
    public void userCapturesParentWindowHandle() {

        WindowPage windowPage = new WindowPage(driver);

        parentWindow = windowPage.getParentWindowHandle();

        logger.info("Parent window handle captured: " + parentWindow);
    }

    @When("user opens a new browser window")
    public void userOpensNewBrowserWindow() {

        WindowPage windowPage = new WindowPage(driver);

        windowPage.clickNewWindowLink();

        logger.info("New browser window opened");
    }

    @Then("two browser windows should be open")
    public void verifyTwoBrowserWindowsAreOpen() {

        WindowPage windowPage = new WindowPage(driver);

        int actualWindowCount = windowPage.getOpenWindowCount();

        Assertions.assertEquals(
                2,
                actualWindowCount,
                "Expected exactly two browser windows to be open"
        );

        logger.info("Verified that two browser windows are open");
    }

    @When("user switches to the child window")
    public void userSwitchesToChildWindow() {

        WindowPage windowPage = new WindowPage(driver);

        windowPage.switchToChildWindow(parentWindow);

        logger.info("Switched to child browser window");
    }

    @Then("the child window title should be {string}")
    public void verifyChildWindowTitle(String expectedTitle) {

        WindowPage windowPage = new WindowPage(driver);

        String actualTitle = windowPage.getCurrentWindowTitle();

        Assertions.assertEquals(
                expectedTitle,
                actualTitle,
                "Child window title does not match"
        );

        logger.info("Child window title verified: " + actualTitle);
    }

    @When("user switches back to the parent window")
    public void userSwitchesBackToParentWindow() {

        WindowPage windowPage = new WindowPage(driver);

        windowPage.switchToParentWindow(parentWindow);

        logger.info("Switched back to parent browser window");
    }

    @Then("the parent window title should be {string}")
    public void verifyParentWindowTitle(String expectedTitle) {

        WindowPage windowPage = new WindowPage(driver);

        String actualTitle = windowPage.getCurrentWindowTitle();

        Assertions.assertEquals(
                expectedTitle,
                actualTitle,
                "Parent window title does not match"
        );

        logger.info("Parent window title verified: " + actualTitle);
    }

    @Given("user opens the mouse hover practice page")
    public void userOpensMouseHoverPracticePage() {
        hoverPage = new HoverPage(driver);
        hoverPage.openHoverPage();
    }

    @When("user hovers over the first profile")
    public void userHoversOverFirstProfile() {
        hoverPage.hoverOverFirstProfile();
    }

    @Then("the first profile caption should be {string}")
    public void firstProfileCaptionShouldBe(String expectedCaption) {
        String actualCaption = hoverPage.getFirstProfileCaption();

        Assertions.assertEquals(expectedCaption, actualCaption);
    }

    @When("user right-clicks the first profile")
    public void userRightClicksFirstProfile() {
        hoverPage.rightClickFirstProfile();
    }

    @When("user double-clicks the first profile")
    public void userDoubleClicksFirstProfile() {
        hoverPage.doubleClickFirstProfile();
    }

    @Given("user opens the drag and drop practice page")
    public void userOpensDragDropPracticePage() {
        dragDropPage = new DragDropPage(driver);
        dragDropPage.openDragDropPage();
    }

    @When("user drags the first column onto the second column")
    public void userDragsFirstColumnOntoSecondColumn() {
        dragDropPage.dragFirstElementToSecond();
    }
    @Then("the first column should display {string}")
    public void firstColumnShouldDisplay(String expectedText) {
        String actualText = dragDropPage.getFirstColumnText();

        Assertions.assertEquals(expectedText, actualText);
    }


    @Given("user opens the iframe practice page")
    public void userOpensIframePracticePage() {
        framePage = new FramePage(driver);
        framePage.openFramePage();
        logger.info("Iframe practice page opened");
    }

    @When("user switches to the editor iframe")
    public void userSwitchesToEditorIframe() {
        framePage.switchToEditorFrame();
        logger.info("Switched to editor iframe");
    }

    @When("user enters {string} into the editor")
    public void userEntersTextIntoEditor(String text) {
        framePage.enterEditorText(text);
        logger.info("Text entered into iframe editor: " + text);
    }

    @Then("the editor should contain {string}")
    public void editorShouldContain(String expectedText) throws InterruptedException {
        Thread.sleep(5000);
        String actualText = framePage.getEditorText();

        Assertions.assertTrue(
                actualText.contains(expectedText),
                "Expected editor text was not found. Actual text: " + actualText
        );

        logger.info("Iframe editor text verified: " + expectedText);
    }

    @When("user switches back to the main page")
    public void userSwitchesBackToMainPage() {
        framePage.switchToMainPage();
        logger.info("Switched back to main page");
    }

    @Given("user opens the file upload page")
    public void userOpensFileUploadPage() {
        uploadPage = new UploadPage(driver);
        uploadPage.openUploadPage();

        logger.info("File upload page opened");
    }

    @When("user selects the sample file")
    public void userSelectsSampleFile() {
        uploadPage.selectSampleFile();

        logger.info("Sample file selected for upload");
    }

    @When("user clicks the upload button")
    public void userClicksUploadButton() {
        uploadPage.clickUploadButton();

        logger.info("Upload button clicked");
    }

    @Then("the uploaded file name should be {string}")
    public void uploadedFileNameShouldBe(String expectedFileName) {

        String actualFileName = uploadPage.getUploadedFileName();

        Assertions.assertEquals(
                expectedFileName,
                actualFileName,
                "Uploaded file name does not match"
        );

        logger.info("Uploaded file verified: " + actualFileName);
    }


    @Given("user opens the file download page")
    public void userOpensFileDownloadPage() {
        downloadPage = new DownloadPage(driver);
        downloadPage.openDownloadPage();

        logger.info("File download page opened");
    }

    @When("user downloads the first available file")
    public void userDownloadsFirstAvailableFile() {
        downloadedFileName = downloadPage.downloadFirstFile();

        logger.info("Download started for: " + downloadedFileName);
    }

    @Then("the downloaded file should exist")
    public void downloadedFileShouldExist() {
        downloadedFile = downloadPage.waitForDownload(downloadedFileName);

        Assertions.assertTrue(
                downloadedFile.exists(),
                "Downloaded file does not exist"
        );

        logger.info("Downloaded file exists: " + downloadedFileName);
    }

    @Then("the downloaded file should not be empty")
    public void downloadedFileShouldNotBeEmpty() {

        Assertions.assertTrue(
                downloadPage.isDownloadedFileValid(downloadedFile),
                "Downloaded file is empty"
        );

        logger.info("Downloaded file is not empty");
    }


    @Given("user opens the web table page")
    public void userOpensWebTablePage() {
        tablePage = new TablePage(driver);
        tablePage.openTablePage();

        logger.info("Web table page opened");
    }

    @Then("the employee table should have {int} rows")
    public void employeeTableShouldHaveRows(int expectedRows) {

        int actualRows = tablePage.getEmployeeTableRowCount();

        Assertions.assertEquals(
                expectedRows,
                actualRows,
                "Employee table row count does not match"
        );

        logger.info("Employee table row count verified: " + actualRows);
    }

    @Then("the employee table should have {int} columns")
    public void employeeTableShouldHaveColumns(int expectedColumns) {

        int actualColumns = tablePage.getEmployeeTableColumnCount();

        Assertions.assertEquals(
                expectedColumns,
                actualColumns,
                "Employee table column count does not match"
        );

        logger.info("Employee table column count verified: " + actualColumns);
    }


    @Then("the employee table cell at row {int} and column {int} should contain {string}")
    public void employeeTableCellShouldContain(
            int rowNumber,
            int columnNumber,
            String expectedValue) {

        String actualValue = tablePage.getEmployeeTableCellValue(
                rowNumber,
                columnNumber
        );

        Assertions.assertEquals(
                expectedValue,
                actualValue,
                "Table cell value does not match"
        );

        logger.info(
                "Verified table cell at row " + rowNumber
                        + ", column " + columnNumber
                        + ": " + actualValue
        );
    }

    @Then("the employee row for last name {string} should contain first name {string}")
    public void employeeRowShouldContainFirstName(
            String lastName,
            String expectedFirstName) {

        List<WebElement> employeeRow =
                tablePage.getEmployeeRowByLastName(lastName);

        Assertions.assertFalse(
                employeeRow.isEmpty(),
                "Employee row was not found for last name: " + lastName
        );

        boolean firstNameFound = false;

        for (WebElement cell : employeeRow) {

            if (cell.getText().trim().equals(expectedFirstName)) {
                firstNameFound = true;
                break;
            }
        }

        Assertions.assertTrue(
                firstNameFound,
                "First name was not found in the employee row: " + expectedFirstName
        );

        logger.info(
                "Verified employee row for: " + lastName
                        + ", first name: " + expectedFirstName
        );
    }

    @Then("the complete employee table should contain {int} rows and {int} columns")
    public void completeEmployeeTableShouldContainRowsAndColumns(
            int expectedRows,
            int expectedColumns) {

        List<List<String>> tableData =
                tablePage.getAllEmployeeTableData();

        Assertions.assertEquals(
                expectedRows,
                tableData.size(),
                "Total table rows do not match"
        );

        for (List<String> row : tableData) {

            Assertions.assertEquals(
                    expectedColumns,
                    row.size(),
                    "Column count does not match in a table row"
            );
        }

        logger.info(
                "Complete employee table verified: "
                        + tableData.size() + " rows and "
                        + expectedColumns + " columns"
        );


    }
    @Given("user opens the cookie test page")
    public void userOpensCookieTestPage() {

        cookiePage = new CookiePage(driver);

        cookiePage.openCookiePage();

        logger.info("Cookie test page opened");
    }

    @When("user adds a cookie with name {string} and value {string}")
    public void userAddsCookie(String name, String value) {

        cookiePage.addBrowserCookie(name, value);

        logger.info("Cookie added: " + name);
    }
    @Then("the cookie {string} should exist")
    public void cookieShouldExist(String cookieName) {

        Assertions.assertTrue(
                cookiePage.isBrowserCookiePresent(cookieName),
                "Cookie was not found: " + cookieName
        );

        logger.info("Cookie verified: " + cookieName);
    }
    @Then("the cookie {string} should have value {string}")
    public void cookieShouldHaveValue(
            String cookieName,
            String expectedValue) {

        String actualValue =
                cookiePage.getBrowserCookieValue(cookieName);

        Assertions.assertEquals(
                expectedValue,
                actualValue,
                "Cookie value does not match"
        );

        logger.info("Cookie value verified: " + cookieName);
    }

    @When("user deletes the cookie {string}")
    public void userDeletesCookie(String cookieName) {

        cookiePage.deleteBrowserCookie(cookieName);

        logger.info("Cookie deleted: " + cookieName);
    }
    @Then("the cookie {string} should not exist")
    public void cookieShouldNotExist(String cookieName) {

        Assertions.assertFalse(
                cookiePage.isBrowserCookiePresent(cookieName),
                "Cookie still exists: " + cookieName
        );

        logger.info("Cookie deletion verified: " + cookieName);
    }

    @When("user deletes all browser cookies")
    public void userDeletesAllBrowserCookies() {

        cookiePage.deleteAllBrowserCookies();

        logger.info("All browser cookies deleted");
    }
    @Then("no browser cookies should exist")
    public void noBrowserCookiesShouldExist() {

        Assertions.assertTrue(
                cookiePage.getAllBrowserCookies().isEmpty(),
                "Some browser cookies still exist"
        );

        logger.info("All browser cookies deletion verified");
    }


}
