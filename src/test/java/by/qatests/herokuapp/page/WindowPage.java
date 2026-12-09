package by.qatests.herokuapp.page;

import by.qatests.herokuapp.page.element.BaseElement;
import by.qatests.herokuapp.page.element.Container;
import by.qatests.herokuapp.page.element.Label;
import by.qatests.herokuapp.page.element.Link;
import by.qatests.herokuapp.service.BrowserManager;
import org.openqa.selenium.By;

public class WindowPage extends BasePage {

    private final Link link = new Link(
            By.xpath("//div[@class='example']//a"), "Link from Window Page");

    private final Label label = new Label(
            By.xpath("//div[@class='example']//h3"), "Label from Window Page");

    public WindowPage() {
        super(new Container(
                By.xpath("//div[@class='example']"), "Container"), "Window Page");
    }

    @Override
    public void openPage() {
        BrowserManager.navigate(baseurl + "/windows");
    }

    public void linkClick() {
        link.click();
    }

    public BaseElement getLink() {
        return link;
    }

    public BaseElement getLabel() {
        return label;
    }
}
