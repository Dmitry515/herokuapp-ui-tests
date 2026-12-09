package by.qatests.herokuapp.page.element;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class Slider extends BaseElement {

    public Slider(By locator, String name) {
        super(locator, name);
    }

    public void clickRight() {
        sendKeys(Keys.ARROW_RIGHT);
    }

    public void clickLeft() {
        sendKeys(Keys.ARROW_LEFT);
    }
}
