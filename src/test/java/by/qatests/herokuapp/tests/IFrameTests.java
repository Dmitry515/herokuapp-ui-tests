package by.qatests.herokuapp.tests;

import by.qatests.herokuapp.page.IFramePage;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class IFrameTests extends BaseTest {

    private IFramePage iFramePage;

    @BeforeMethod
    public void setUp() {
        iFramePage = new IFramePage();
    }

    @Test
    public void test() {
        iFramePage.openPage();
        Assert.assertTrue(iFramePage.isDisplayed(), "IFrame page did not displayed");

        iFramePage.clearingFrameArea();
        Assert.assertEquals(iFramePage.getTextFrameArea(), "", "Frame area did not cleared");

        iFramePage.sendKeysInFrameBody("Enter test text");
        Assert.assertEquals(iFramePage.getTextFrameArea(), "Enter test text", "Text is wrong");

        iFramePage.sendKeysInFrameBody(Keys.chord(Keys.CONTROL, "a"));
        iFramePage.clickBoldButton();
        Assert.assertTrue(iFramePage.isBoldTextFrameDisplayed(), "Bold text did not displayed");
        Assert.assertEquals(iFramePage.getBoldText(), "Enter test text", "Bold text displays incorrectly");

    }
}
