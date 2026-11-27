
package com.framework.pages;

import com.framework.utils.UploadUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.nio.file.Paths;

public class UploadPage extends BasePage {

    private static final String UPLOAD_PAGE_URL =
            "https://the-internet.herokuapp.com/upload";

    private static final By FILE_INPUT =
            By.id("file-upload");

    private static final By UPLOAD_BUTTON =
            By.id("file-submit");

    private static final By UPLOADED_FILE_NAME =
            By.id("uploaded-files");

    public UploadPage(WebDriver driver) {
        super(driver);
    }

    public void openUploadPage() {
        driver.get(UPLOAD_PAGE_URL);
    }

    public void selectSampleFile() {

        String filePath = Paths.get(
                "src/test/resources/testfiles/sample-upload.txt"
        ).toAbsolutePath().toString();

        WebElement fileInput =
                waitUtils.waitForElementToBePresent(FILE_INPUT);

        uploadUtils.uploadFile(fileInput, filePath);
    }

    public void clickUploadButton() {
        clickElement(UPLOAD_BUTTON);
    }

    public String getUploadedFileName() {
        return waitUtils
                .waitForElementToBeVisible(UPLOADED_FILE_NAME)
                .getText();
    }
}
