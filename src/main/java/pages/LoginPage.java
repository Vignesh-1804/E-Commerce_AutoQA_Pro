package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()=' Signup / Login']")
    WebElement signupLoginButton;

    @FindBy(xpath = "//input[@data-qa='login-email']")
    WebElement emailField;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    WebElement passwordField;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    WebElement loginButton;

    public void login(String email,
                      String password) {

        click(signupLoginButton);

        type(emailField, email);

        type(passwordField, password);

        click(loginButton);
    }
}