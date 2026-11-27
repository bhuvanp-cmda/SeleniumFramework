
import com.framework.factory.DriverFactory;
import com.framework.utils.ConfigReader;

import org.openqa.selenium.WebDriver;

public class FirstSeleniumTest {

    public static void main(String[] args) {

        // Load configuration
        ConfigReader.loadProperties();

        // Get browser instance from DriverFactory
        WebDriver driver = DriverFactory.createDriver();

        try {

            // Open application
            String url = ConfigReader.getProperty("url");

            driver.get(url);

            // Print browser details
            System.out.println("Page Title: " + driver.getTitle());

            System.out.println("Current URL: " + driver.getCurrentUrl());

            // Verify title
            if (driver.getTitle().equals("Swag Labs")) {

                System.out.println("TEST PASSED");

            } else {

                System.out.println("TEST FAILED");
            }

        } finally {

            // Close browser
            driver.quit();
        }
    }
}
