package by.qatests.herokuapp.page.element;

import org.openqa.selenium.By;

public class TextInput extends BaseElement {

    public TextInput(By locator, String name) {
        super(locator, name);
    }

    public void input(CharSequence... keys) {
        clear();
        sendKeys(keys);
    }
}
