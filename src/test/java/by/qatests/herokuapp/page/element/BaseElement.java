package by.qatests.herokuapp.page.element;

import by.qatests.herokuapp.driver.DriverSingleton;
import by.qatests.herokuapp.service.TestConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

import static by.qatests.herokuapp.utils.Constants.ENV;
import static by.qatests.herokuapp.utils.Constants.WAIT_TIME;

public abstract class BaseElement {

    protected final Logger logger = LoggerFactory.getLogger(getClass());
    private static final long waitTime = Long.parseLong(TestConfigReader.getValue(ENV, WAIT_TIME));

    protected By locator;
    protected String name;

    public BaseElement(By locator, String name) {
        this.locator = locator;
        this.name = name;
    }

    public WebElement findElement() {
        return defaultExpectation(locator, waitTime);
    }

    public void sendKeys(CharSequence... keys) {
        logger.info("Enter text into [{}]", name);
        findElement().sendKeys(keys);
    }

    public void click() {
        logger.info("Clicking: [{}]", name);
        findElement().click();
    }

    public void clear() {
        logger.info("Clearing: [{}]", name);
        findElement().clear();
    }

    public boolean isDisplayed() {
        boolean result = findElement().isDisplayed();
        logger.info("Checking visibility of element: [{}]. Result: [{}]", name, result);
        return result;
    }

    public String getText() {
        return findElement().getText();
    }

    public void moveToElement() {
        logger.info("Moving to {}", name);
        new Actions(DriverSingleton.getDriver()).moveToElement(findElement()).perform();
    }

    public WebElement defaultExpectation(By locator, long waitTime) {
        WebDriverWait wait = new WebDriverWait(DriverSingleton.getDriver(), Duration.ofSeconds(waitTime));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


}
