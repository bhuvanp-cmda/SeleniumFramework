
package com.framework.factory;

import com.framework.exceptions.BrowserInitializationException;
import com.framework.utils.ConfigReader;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import com.framework.utils.LoggerUtil;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    private static final Logger logger =
            LoggerUtil.getLogger(DriverFactory.class);

    public static WebDriver createDriver() {

        // Read browser from configuration
        String browser = ConfigReader.getProperty("browser");
        if (browser == null || browser.isBlank()) {
            throw new IllegalArgumentException(
                    "Browser is not configured in config.properties");
        }
        WebDriver driver;

        // Chrome
        if (browser.equalsIgnoreCase("chrome")) {
            // Configure download directory
            String downloadPath = System.getProperty("user.dir")
                    + File.separator + "target"
                    + File.separator + "downloads";

            File downloadDirectory = new File(downloadPath);

// Create directory if it does not exist
            downloadDirectory.mkdirs();

// Chrome download preferences
            Map<String, Object> preferences = new HashMap<>();

            preferences.put("download.default_directory", downloadPath);
            preferences.put("download.prompt_for_download", false);
            preferences.put("download.directory_upgrade", true);

            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs", preferences);




            String headless = ConfigReader.getProperty("headless");

            if (Boolean.parseBoolean(headless)) {
                options.addArguments("--headless=new");
            }

            try {
                driver = new ChromeDriver(options);
                logger.info("Chrome browser launched successfully");

            } catch (Exception e) {
                logger.error("Failed to launch Chrome browser", e);

                throw new BrowserInitializationException(
                        "Unable to initialize Chrome browser", e
                );
            }
        }

        // Firefox
        else if (browser.equalsIgnoreCase("firefox")) {

            FirefoxOptions options = new FirefoxOptions();

            driver = new FirefoxDriver(options);
            logger.info("Browser launched successfully");

        }

        // Edge
        else if (browser.equalsIgnoreCase("edge")) {

            EdgeOptions options = new EdgeOptions();

            driver = new EdgeDriver(options);
            logger.info("Browser launched successfully");

        }

        else {

            throw new IllegalArgumentException(
                    "Unsupported browser: " + browser);
        }

        // Maximize browser
        driver.manage().window().maximize();

        return driver;
    }
}
