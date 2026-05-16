package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ValidationPage extends BasePage {

    public ValidationPage(WebDriver driver) {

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

    public void openSignupPage() {

        click(signupLoginButton);
    }

    public void submitEmptyRegistration() {

        openSignupPage();

        click(signupButton);
    }

    public void enterInvalidEmail(String email) {

        openSignupPage();

        type(emailField, email);

        click(signupButton);
    }

    public boolean isValidationDisplayed() {

        return signupButton.isDisplayed();
    }
}