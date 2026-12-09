package by.qatests.herokuapp.page;

import by.qatests.herokuapp.page.element.Container;
import by.qatests.herokuapp.page.element.Label;
import by.qatests.herokuapp.page.element.Slider;
import by.qatests.herokuapp.service.BrowserManager;
import org.openqa.selenium.By;

public class SliderPage extends BasePage {

    private final Label counter = new Label(By.xpath("//span[@id='range']"), "Number Counter");

    private final Slider slider = new Slider(By.xpath("//input[@type='range']"), "Slider Scale");

    public SliderPage() {
        super(new Container(
                By.xpath("//div[@class='example']"), "Container"), "Slider Page");
    }

    @Override
    public void openPage() {
        BrowserManager.navigate(baseurl + "/horizontal_slider");
    }

    public void clickRight(long clicksNumber) {
        for (int i = 1; i <= clicksNumber; i++) {
            slider.clickRight();
        }
    }

    public void clickLeft(long clicksNumber) {
        for (int i = 1; i <= clicksNumber; i++) {
            slider.clickLeft();
        }
    }

    public String getCounterText() {
        return counter.getText();
    }
}
