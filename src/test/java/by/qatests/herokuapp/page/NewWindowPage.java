package by.qatests.herokuapp.page;

import by.qatests.herokuapp.page.element.BaseElement;
import by.qatests.herokuapp.page.element.Container;
import by.qatests.herokuapp.page.element.Label;
import by.qatests.herokuapp.service.BrowserManager;
import org.openqa.selenium.By;

public class NewWindowPage extends BasePage {

    private final Label label = new Label(By.xpath("//div[@class='example']//h3"),
            "Notice from New Window Page");

    public NewWindowPage() {
        super(new Container(
                By.xpath("//div[@class='example']"), "Container"), "New Window Page");
    }

    @Override
    public void openPage() {
        BrowserManager.navigate(baseurl + "/windows/new");
    }

    public BaseElement getLabel() {
        return label;
    }
}
