
package com.framework.utils;

import org.openqa.selenium.WebElement;

import java.io.File;

public class UploadUtils {

    public void uploadFile(WebElement fileInput, String filePath) {

        File file = new File(filePath);

        // Validate that the file exists
        if (!file.exists()) {
            throw new IllegalArgumentException(
                    "File does not exist: " + filePath
            );
        }

        // Validate that the path points to a file
        if (!file.isFile()) {
            throw new IllegalArgumentException(
                    "Provided path is not a file: " + filePath
            );
        }

        // Upload using the absolute file path
        fileInput.sendKeys(file.getAbsolutePath());
    }
}
