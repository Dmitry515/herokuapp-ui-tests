package by.qatests.herokuapp.page;

import by.qatests.herokuapp.page.element.Button;
import by.qatests.herokuapp.page.element.Container;
import by.qatests.herokuapp.service.BrowserManager;
import org.openqa.selenium.By;

public class IFramePage extends BasePage {

    private TextArea textArea = new TextArea();

    private final Button buttonB = new Button(By.xpath(
            "//button[@aria-label='Bold']"), "Bold Button");

    public IFramePage() {
        super(new Container(
                By.xpath("//div[@class='example']"), "Container"), "IFrame Page");
    }

    @Override
    public void openPage() {
        BrowserManager.navigate(baseurl + "/iframe");
    }

    public void sendKeysInFrameBody(CharSequence... keys) {
        switchToFrameAreaText();
        textArea.sendKeysInFrame(keys);
        BrowserManager.switchToDefaultWindow();
    }

    public void clickBoldButton() {
        BrowserManager.switchToDefaultWindow();
        buttonB.click();
    }

    public void clearingFrameArea() {
        switchToFrameAreaText();
        textArea.clear();
        BrowserManager.switchToDefaultWindow();
    }

    public boolean isBoldTextFrameDisplayed() {
        switchToFrameAreaText();
        boolean isDisplayed = textArea.isBoldTextDisplayed();
        BrowserManager.switchToDefaultWindow();
        return isDisplayed;
    }

    public String getTextFrameArea() {
        switchToFrameAreaText();
        String text = textArea.getTextFromFrame();
        BrowserManager.switchToDefaultWindow();
        return text;
    }

    public String getBoldText() {
        switchToFrameAreaText();
        String text = textArea.getBoldKeys();
        BrowserManager.switchToDefaultWindow();
        return text;
    }


    private void switchToFrameAreaText() {
        BrowserManager.switchToFrame("mce_0_ifr");
    }
}
