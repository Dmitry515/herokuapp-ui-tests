package by.qatests.herokuapp.tests;

import by.qatests.herokuapp.page.NewWindowPage;
import by.qatests.herokuapp.page.WindowPage;
import by.qatests.herokuapp.service.BrowserManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.Set;

public class WindowsTests extends BaseTest {

    private WindowPage windowPage;
    private NewWindowPage newWindowPage;
    private Set<String> openedWindows;

    @BeforeMethod
    public void SetUp() {
        windowPage = new WindowPage();
        newWindowPage = new NewWindowPage();
        openedWindows = new HashSet<>();
    }

    @Test
    public void positiveTest() {
        windowPage.openPage();
        Assert.assertEquals(windowPage.getLabel().getText(), "Opening a new window",
                "Label text is wrong");
        Assert.assertEquals(windowPage.getLink().getText(), "Click Here",
                "Link text is wrong");

        String handleMainWindow = BrowserManager.getCurrentWindowHandle();
        openedWindows.add(handleMainWindow);
        windowPage.linkClick();
        BrowserManager.switchToNewWindow(openedWindows);
        String handleNewWindow = BrowserManager.getCurrentWindowHandle();
        openedWindows.add(handleNewWindow);

        Assert.assertTrue(newWindowPage.isDisplayed(), "New Window Page did not displayed");
        Assert.assertEquals(newWindowPage.getLabel().getText(), "New Window",
                "Label text is wrong");

        BrowserManager.closeWindow(handleNewWindow);
        BrowserManager.switchWindow(handleMainWindow);

        Assert.assertTrue(BrowserManager.isWindowClosed(handleNewWindow), "New Window did not closed");
        Assert.assertTrue(windowPage.isDisplayed(), "Main window is not displayed");
    }
}
