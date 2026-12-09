package by.qatests.herokuapp.driver;

import by.qatests.herokuapp.service.BrowserFactory;
import by.qatests.herokuapp.service.TestConfigReader;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static by.qatests.herokuapp.utils.Constants.BROWSER;
import static by.qatests.herokuapp.utils.Constants.ENV;

public class DriverSingleton {
    private static final Logger logger = LoggerFactory.getLogger(DriverSingleton.class);

    private static DriverSingleton singleton;
    private static WebDriver driver;

    private DriverSingleton() {
        logger.info("Opening browser window...");
        driver = BrowserFactory.getBrowser(TestConfigReader.getValue(ENV, BROWSER));
        driver.manage().window().maximize();
    }

    public static WebDriver getDriver() {
        if (singleton == null) {
            singleton = new DriverSingleton();
        }
        return driver;
    }

    public static void closeDriver() {
        logger.info("Closing browser session...");
        if (driver != null) {
            driver.quit();
            driver = null;
            singleton = null;
        }
    }
}
