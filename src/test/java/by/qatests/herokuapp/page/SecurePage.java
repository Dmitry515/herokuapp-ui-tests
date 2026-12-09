package by.qatests.herokuapp.page;

import by.qatests.herokuapp.driver.DriverSingleton;
import by.qatests.herokuapp.page.element.BaseElement;
import by.qatests.herokuapp.page.element.Button;
import by.qatests.herokuapp.page.element.Container;
import by.qatests.herokuapp.page.element.Notice;
import org.openqa.selenium.By;

public class SecurePage extends BasePage {

    private final Button logOut = new Button(By.linkText("Logout"), "Log Out Button");

    private final Notice notice = new Notice(
            By.xpath("//div[@id='flash' and contains(@class, 'success')]"), "Log In Notice");

    public SecurePage() {
        super(new Container(By.xpath("//div[@id='content']"), "Container"),
                "Secure Page");
    }

    @Override
    public void openPage() {
        DriverSingleton.getDriver().get(baseurl + "/secure");
    }

    public void logOutClick() {
        logOut.click();
    }

    public BaseElement getNotice() {
        return notice;
    }
}
