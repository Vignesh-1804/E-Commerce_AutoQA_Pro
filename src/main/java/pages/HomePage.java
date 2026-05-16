// HomePage.java

package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()=' Products']")
    WebElement productsButton;

    @FindBy(xpath = "//a[text()=' Cart']")
    WebElement cartButton;

    @FindBy(xpath = "//a[text()=' Signup / Login']")
    WebElement signupLoginButton;

    public void openProductsPage() {

        click(productsButton);
    }

    public void openCartPage() {

        click(cartButton);
    }

    public void openLoginPage() {

        click(signupLoginButton);
    }
}