package by.qatests.herokuapp.tests;

import by.qatests.herokuapp.page.LoginPage;
import by.qatests.herokuapp.page.SecurePage;
import by.qatests.herokuapp.service.TestConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static by.qatests.herokuapp.utils.Constants.*;

public class LoginTests extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        loginPage = new LoginPage();
    }

    @Test
    public void positiveTest() {
        loginPage.openPage();
        SecurePage securePage = loginPage.authorization(getLogin(), getPassword());
        Assert.assertTrue(securePage.isDisplayed(), "Secure Page did not open after authorization");
        Assert.assertTrue(securePage.getNotice().getText().contains("You logged into a secure area!"),
                "Log In Notice did not displayed");
        securePage.logOutClick();
        Assert.assertTrue(loginPage.isDisplayed(), "Login Page did not open after logout");
    }

    @Test
    public void negativePasswordTest() {
        loginPage.openPage();
        loginPage.loginInput(getLogin());
        loginPage.passwordInput(getWrongPassword());
        loginPage.logInButton();
        Assert.assertTrue(loginPage.isDisplayed(), "Login Page did not displayed");

        Assert.assertTrue(loginPage.getNotice().isDisplayed(), "Notice Error did not displayed");
        Assert.assertTrue(loginPage.getNotice().getText().contains("Your password is invalid!"),
                "Incorrect notice text");
    }

    public String getLogin() {
        return TestConfigReader.getValue(DATA, LOGIN);
    }

    public String getPassword() {
        return TestConfigReader.getValue(DATA, PASSWORD);
    }

    public String getWrongPassword() {
        return TestConfigReader.getValue(DATA, WRONG_PASSWORD);
    }
}
