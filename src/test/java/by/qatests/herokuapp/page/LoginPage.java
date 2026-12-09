package by.qatests.herokuapp.page;

import by.qatests.herokuapp.page.element.*;
import by.qatests.herokuapp.service.BrowserManager;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final TextInput loginElement = new TextInput(
            By.xpath("//input[@id='username']"), "Username Input Field");

    private final TextInput passwordElement = new TextInput(
            By.xpath("//input[@id='password']"), "Password Input Field");

    private final Button logIn = new Button(
            By.xpath("//button[@class='radius']"), "Log In Button");

    private final Notice notice = new Notice(
            By.xpath("//div[@id='flash' and contains(@class, 'error')]"), "Error Notice");

    public LoginPage() {
        super(new Container(
                By.xpath("//div[@class='example']"), "Container"), "Login Page");
    }

    @Override
    public void openPage() {
        BrowserManager.navigate(baseurl + "/login");
    }

    public void loginInput(String login) {
        loginElement.input(login);
    }

    public void passwordInput(String password) {
        passwordElement.input(password);
    }

    public void logInButton() {
        logIn.click();
    }

    public BaseElement getNotice() {
        return notice;
    }

    public SecurePage authorization(String login, String password) {
        loginElement.input(login);

        passwordElement.input(password);

        logIn.click();

        return new SecurePage();
    }
}
