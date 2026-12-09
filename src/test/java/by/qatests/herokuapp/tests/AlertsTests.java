package by.qatests.herokuapp.tests;

import by.qatests.herokuapp.page.AlertsPage;
import by.qatests.herokuapp.service.BrowserManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertsTests extends BaseTest {

    private AlertsPage alertsPage;

    @BeforeMethod
    public void setUp() {
        alertsPage = new AlertsPage();
    }

    @Test
    public void positiveTest() {
        alertsPage.openPage();
        alertsPage.alertClick();
        Assert.assertEquals(BrowserManager.getAlertText(), "I am a JS Alert",
                "Alert text is wrong");
        BrowserManager.acceptAlert();
        Assert.assertTrue(alertsPage.getNotice().isDisplayed(), "Notice did not displayed");
        Assert.assertEquals(alertsPage.getNotice().getText(), "You successfully clicked an alert",
                "Notice text is wrong");

        alertsPage.confirmClick();
        Assert.assertEquals(BrowserManager.getAlertText(), "I am a JS Confirm",
                "Alert text is wrong");
        BrowserManager.acceptAlert();
        Assert.assertTrue(alertsPage.getNotice().isDisplayed(), "Notice did not displayed");
        Assert.assertEquals(alertsPage.getNotice().getText(), "You clicked: Ok",
                "Notice text is wrong");

        alertsPage.confirmClick();
        BrowserManager.dismissAlert();
        Assert.assertTrue(alertsPage.getNotice().isDisplayed(), "Notice did not displayed");
        Assert.assertEquals(alertsPage.getNotice().getText(), "You clicked: Cancel",
                "Notice text is wrong");

        alertsPage.promptClick();
        Assert.assertEquals(BrowserManager.getAlertText(), "I am a JS prompt",
                "Alert text is wrong");
        BrowserManager.inputText(".");
        BrowserManager.acceptAlert();
        Assert.assertTrue(alertsPage.getNotice().isDisplayed(), "Notice did not displayed");
        Assert.assertEquals(alertsPage.getNotice().getText(), "You entered: .",
                "Notice text is wrong");

        alertsPage.promptClick();
        BrowserManager.dismissAlert();
        Assert.assertTrue(alertsPage.getNotice().isDisplayed(), "Notice did not displayed");
        Assert.assertEquals(alertsPage.getNotice().getText(), "You entered: null",
                "Notice text is wrong");

        alertsPage.promptClick();
        BrowserManager.acceptAlert();
        Assert.assertTrue(alertsPage.getNotice().isDisplayed(), "Notice did not displayed");
        Assert.assertEquals(alertsPage.getNotice().getText(), "You entered:",
                "Notice text is wrong");
    }
}
