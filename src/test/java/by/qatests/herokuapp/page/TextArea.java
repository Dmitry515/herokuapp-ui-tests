package by.qatests.herokuapp.page;

import by.qatests.herokuapp.page.element.Container;
import by.qatests.herokuapp.page.element.Label;
import by.qatests.herokuapp.page.element.TextInput;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class TextArea extends IFrame {

    private final Label allText = new Label(
            By.xpath("//body[@id='tinymce']"), "All Text");

    private final Label boldText = new Label(
            By.xpath("//body[@id='tinymce']//p//strong"), "Bold Text");

    private final TextInput textInput = new TextInput(
            By.xpath("//body[@id='tinymce']"), "Input Text Area");

    public TextArea() {
        super(new Container(
                By.xpath("//body[@id='tinymce']"), "Container"), "Text Area from IFrame");
    }

    public String getTextFromFrame() {
        return allText.getText();
    }

    public String getBoldKeys() {
        return boldText.getText();
    }

    public boolean isBoldTextDisplayed() {
        return boldText.isDisplayed();
    }

    public void sendKeysInFrame(CharSequence... keys) {
        textInput.click();
        textInput.sendKeys(keys);
    }

    public void clear() {
        sendKeysInFrame(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
    }
}
