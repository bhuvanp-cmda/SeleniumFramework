
package com.framework.hooks;

import com.framework.factory.DriverFactory;
import com.framework.utils.ConfigReader;
import com.framework.context.ScenarioContext;

import io.cucumber.java.Before;
import io.cucumber.java.After;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import com.framework.utils.LoggerUtil;
import org.apache.logging.log4j.Logger;

public class Hooks {

    private final ScenarioContext scenarioContext;
    private static final Logger logger =
            LoggerUtil.getLogger(Hooks.class);

    // Constructor injection
    public Hooks(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Before
    public void setUp() {

        ConfigReader.loadProperties();

        WebDriver driver = DriverFactory.createDriver();

        logger.info("Thread ID: " + Thread.currentThread().getId()
                + " | WebDriver: " + driver);


        scenarioContext.setDriver(driver);

        String url = ConfigReader.getProperty("url");
        driver.get(url);

        logger.info("Browser launched and application opened");
    }


    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = scenarioContext.getDriver();

        try {
            if (scenario.isFailed() && driver != null) {

                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                scenario.attach(
                        screenshot,
                        "image/png",
                        "Failure Screenshot"
                );

                logger.info("Screenshot captured for failed scenario");
            }

        } finally {

            if (driver != null) {
                try {
                    driver.quit();
                    logger.info("Browser closed successfully");

                } finally {
                    scenarioContext.setDriver(null);
                }
            }
        }
    }

}
