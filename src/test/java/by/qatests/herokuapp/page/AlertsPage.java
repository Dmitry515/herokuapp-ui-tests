package by.qatests.herokuapp.page;

import by.qatests.herokuapp.page.element.BaseElement;
import by.qatests.herokuapp.page.element.Button;
import by.qatests.herokuapp.page.element.Container;
import by.qatests.herokuapp.page.element.Notice;
import by.qatests.herokuapp.service.BrowserManager;
import org.openqa.selenium.By;

public class AlertsPage extends BasePage {

    private final Button jsAlert = new Button(
            By.xpath("//button[@onclick='jsAlert()']"), "Alert Button");

    private final Button jsConfirm = new Button(
            By.xpath("//button[@onclick='jsConfirm()']"), "Confirm Button");

    private final Button jsPrompt = new Button(
            By.xpath("//button[@onclick='jsPrompt()']"), "Prompt Button");

    private final Notice notice = new Notice(
            By.xpath("//p[@id='result']"), "Result Notice");

    public AlertsPage() {
        super(new Container(
                By.xpath("//div[@class='example']"), "Container"), "Alerts Page");
    }

    @Override
    public void openPage() {
        BrowserManager.navigate(baseurl + "/javascript_alerts");
    }

    public void alertClick() {
        jsAlert.click();
    }

    public void confirmClick() {
        jsConfirm.click();
    }

    public void promptClick() {
        jsPrompt.click();
    }

    public BaseElement getNotice() {
        return notice;
    }
}
