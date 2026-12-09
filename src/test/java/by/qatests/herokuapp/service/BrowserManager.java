package by.qatests.herokuapp.service;

import by.qatests.herokuapp.driver.DriverSingleton;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.Set;

import static by.qatests.herokuapp.utils.Constants.ENV;
import static by.qatests.herokuapp.utils.Constants.WAIT_TIME;

public class BrowserManager {

    private static final Logger logger = LoggerFactory.getLogger(BrowserManager.class);

    private static final long waitTime = Long.parseLong(TestConfigReader.getValue(ENV, WAIT_TIME));

    public static WebDriver getDriver() {
        return DriverSingleton.getDriver();
    }

    public static void navigate(String address) {
        getDriver().get(address);
    }

    public static String getCurrentWindowHandle() {
        logger.info("Getting current window handle");
        return getDriver().getWindowHandle();
    }

    public static void switchWindow(String windowHandle) {
        logger.info("Switching to window: {}", windowHandle);
        getDriver().switchTo().window(windowHandle);
    }

    public static void switchToNewWindow(Set<String> openedWindows) {
        logger.info("Switching to new window");
        for (String handle : getDriver().getWindowHandles()) {
            if (!openedWindows.contains(handle)) {
                switchWindow(handle);
                break;
            }
        }
    }

    public static void closeWindow(String windowHandler) {
        String currentWindowHandler = getCurrentWindowHandle();
        if (windowHandler.equals(currentWindowHandler)) {
            closeCurrentWindow();
        } else {
            switchWindow(windowHandler);
            closeCurrentWindow();
            switchWindow(currentWindowHandler);
        }
    }

    private static void closeCurrentWindow() {
        logger.info("Closing window {}", getCurrentWindowHandle());
        getDriver().close();
    }

    public static boolean isWindowClosed(String windowHandle) {
        return !getDriver().getWindowHandles().contains(windowHandle);
    }

    private static Alert getAlert() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(waitTime));
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    public static void acceptAlert() {
        logger.info("Accepting alert");
        getAlert().accept();
    }

    public static void dismissAlert() {
        logger.info("Dismissing Alert");
        getAlert().dismiss();
    }

    public static void inputText(String text) {
        logger.info("Input text into alert");
        getAlert().sendKeys(text);
    }

    public static String getAlertText() {
        logger.info("Getting text from alert");
        return getAlert().getText();
    }

    public static void switchToFrame(String nameOrId) {
        logger.info("Switch to frame {}", nameOrId);
        getDriver().switchTo().frame(nameOrId);
    }

    public static void switchToDefaultWindow() {
        logger.info("Switch to default window");
        getDriver().switchTo().defaultContent();
    }

    public static String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }

    public static void navigateBack() {
        getDriver().navigate().back();
    }
}
