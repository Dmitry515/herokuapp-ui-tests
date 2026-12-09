package by.qatests.herokuapp.page;

import by.qatests.herokuapp.page.element.Container;
import by.qatests.herokuapp.page.element.Label;
import by.qatests.herokuapp.page.element.Link;
import by.qatests.herokuapp.service.BrowserManager;
import org.openqa.selenium.By;

public class HoversPage extends BasePage {

    private Container figure;
    private Label userNameLabel;
    private Link userProfile;

    public HoversPage() {
        super(new Container(
                By.xpath("//div[@class='example']"), "Container"), "Hovers Page");
    }

    public HoversPage(String userNumber) {
        this();
        String baseXPath = "//div[@class='figure']" + "[" + userNumber + "]";
        figure = new Container(By.xpath(baseXPath), "Figure Container");
        userNameLabel = new Label(By.xpath(baseXPath + "//h5"), "User Name Label");
        userProfile = new Link(By.xpath(baseXPath + "//a"), "User Profile Link");
    }

    @Override
    public void openPage() {
        BrowserManager.navigate(baseurl + "/hovers");
    }

    public void moveToFigure() {
        figure.moveToElement();
    }

    public String getLabelText() {
        return userNameLabel.getText();
    }

    public void profileClick() {
        userProfile.click();
    }

    public boolean linkIsDisplayed() {
        return userProfile.isDisplayed();
    }

    public boolean labelIsDisplayed() {
        return userNameLabel.isDisplayed();
    }
}
