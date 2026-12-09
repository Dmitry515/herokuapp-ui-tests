package by.qatests.herokuapp.tests;

import by.qatests.herokuapp.page.SliderPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SliderTests extends BaseTest {

    private SliderPage sliderPage;
    private final String ERROR_MESSAGE = "Counter value is wrong";

    @BeforeMethod
    public void setUp() {
        sliderPage = new SliderPage();
    }

    @Test
    public void test() {
        sliderPage.openPage();
        Assert.assertTrue(sliderPage.isDisplayed(), "Slider Page did not displayed");

        sliderPage.clickRight(4);
        Assert.assertEquals(sliderPage.getCounterText(), "2", ERROR_MESSAGE);

        sliderPage.clickLeft(1);
        Assert.assertEquals(sliderPage.getCounterText(), "1.5", ERROR_MESSAGE);

        sliderPage.clickLeft(5);
        Assert.assertEquals(sliderPage.getCounterText(), "0", ERROR_MESSAGE);

        sliderPage.clickRight(12);
        Assert.assertEquals(sliderPage.getCounterText(), "5", ERROR_MESSAGE);
    }
}
