package by.qatests.herokuapp.tests;

import by.qatests.herokuapp.page.HoversPage;
import by.qatests.herokuapp.service.BrowserManager;
import by.qatests.herokuapp.service.TestConfigReader;
import by.qatests.herokuapp.tests.dataproviders.UserDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

import static by.qatests.herokuapp.utils.Constants.BASE_URL;
import static by.qatests.herokuapp.utils.Constants.ENV;

public class HoversTests extends BaseTest {

    @Test(dataProvider = "user_data", dataProviderClass = UserDataProvider.class)
    public void test(String userName, String userLink, String userNumber) {
        HoversPage hoversPage = new HoversPage(userNumber);
        hoversPage.openPage();

        Assert.assertTrue(hoversPage.isDisplayed(), "Hovers Page did not displayed");

        hoversPage.moveToFigure();
        Assert.assertTrue(hoversPage.labelIsDisplayed(), "Label did not displayed");
        Assert.assertEquals(hoversPage.getLabelText(), userName, "User Name is wrong");
        Assert.assertTrue(hoversPage.linkIsDisplayed(), "Link to profile did not displayed");

        hoversPage.profileClick();
        Assert.assertEquals(BrowserManager.getCurrentUrl(), TestConfigReader.getValue(ENV, BASE_URL) +
                userLink, "Profile Page did not opened");

        BrowserManager.navigateBack();
        Assert.assertTrue(hoversPage.isDisplayed(), "Hovers Page did not displayed");
    }
}
