
package com.framework.utils;

import java.io.File;
import java.time.Duration;

public class DownloadUtils {

    // Check whether a file exists in the download directory
    public boolean isFileDownloaded(String downloadDirectory,
                                    String fileName) {

        File file = new File(downloadDirectory, fileName);

        return file.exists() && file.isFile();
    }

    // Wait until the downloaded file appears
    public File waitForFileDownload(String downloadDirectory,
                                    String fileName,
                                    int timeoutInSeconds) {

        File downloadedFile = new File(downloadDirectory, fileName);

        long endTime = System.currentTimeMillis()
                + Duration.ofSeconds(timeoutInSeconds).toMillis();

        while (System.currentTimeMillis() < endTime) {

            if (downloadedFile.exists()
                    && downloadedFile.isFile()
                    && downloadedFile.length() > 0
                    && !isDownloadInProgress(downloadDirectory)) {

                return downloadedFile;
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();

                throw new RuntimeException(
                        "File download wait was interrupted", e
                );
            }
        }

        throw new RuntimeException(
                "File was not downloaded within "
                        + timeoutInSeconds + " seconds: " + fileName
        );
    }

    // Check whether Chrome has a temporary download in progress
    private boolean isDownloadInProgress(String downloadDirectory) {

        File directory = new File(downloadDirectory);

        File[] files = directory.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.getName().endsWith(".crdownload")) {
                    return true;
                }
            }
        }

        return false;
    }

    // Verify that the downloaded file is not empty
    public boolean isFileNotEmpty(File file) {

        return file.exists()
                && file.isFile()
                && file.length() > 0;
    }

    // Get the absolute path of the downloaded file
    public String getDownloadedFilePath(File file) {

        return file.getAbsolutePath();
    }
}
