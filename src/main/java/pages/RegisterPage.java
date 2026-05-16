package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends BasePage {

    public RegisterPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()=' Signup / Login']")
    WebElement signupLoginButton;

    @FindBy(xpath = "//input[@data-qa='signup-name']")
    WebElement nameField;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement emailField;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    WebElement signupButton;

    @FindBy(xpath = "//b[text()='Enter Account Information']")
    WebElement enterAccountInfoText;

    public void registerUser(String name,
                             String email) {

        click(signupLoginButton);

        type(nameField, name);

        type(emailField, email);

        click(signupButton);
    }

    public boolean isRegistrationPageDisplayed() {

        return enterAccountInfoText.isDisplayed();
    }
}