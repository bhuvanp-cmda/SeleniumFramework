
package com.framework.pages;

import com.framework.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.util.List;

public class DownloadPage extends BasePage {

    private static final String DOWNLOAD_PAGE_URL =
            "https://the-internet.herokuapp.com/download";

    private static final By DOWNLOAD_LINKS =
            By.cssSelector(".example a");

    private static final String DOWNLOAD_DIRECTORY =
            System.getProperty("user.dir")
                    + File.separator + "target"
                    + File.separator + "downloads";

    public DownloadPage(WebDriver driver) {
        super(driver);
    }

    public void openDownloadPage() {
        driver.get(DOWNLOAD_PAGE_URL);
    }

//    public void downloadFirstFile() {
//
//        waitUtils.waitForElementToBePresent(DOWNLOAD_LINKS);
//
//        List<WebElement> downloadLinks =
//                driver.findElements(DOWNLOAD_LINKS);
//
//        downloadLinks.get(0).click();
//    }
    public String downloadFirstFile() {

        waitUtils.waitForElementToBePresent(DOWNLOAD_LINKS);

        List<WebElement> downloadLinks =
                driver.findElements(DOWNLOAD_LINKS);

        WebElement firstLink = downloadLinks.get(0);

        String fileUrl = firstLink.getAttribute("href");

        String fileName = fileUrl.substring(
                fileUrl.lastIndexOf("/") + 1
        );

        firstLink.click();

        return fileName;
    }


    public File waitForDownload(String fileName) {

        return downloadUtils.waitForFileDownload(
                DOWNLOAD_DIRECTORY,
                fileName,
                30
        );
    }

    public boolean isDownloadedFileValid(File file) {

        return downloadUtils.isFileNotEmpty(file);
    }
    public String getDownloadDirectory() {
        return DOWNLOAD_DIRECTORY;
    }
}
