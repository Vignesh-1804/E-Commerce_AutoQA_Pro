package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath =
            "(//a[contains(text(),'Add to cart')])[1]")
    WebElement addToCartButton;

    @FindBy(xpath =
            "//button[text()='Continue Shopping']")
    WebElement continueShoppingButton;

    @FindBy(xpath =
            "//a[text()=' Cart']")
    WebElement cartButton;

    @FindBy(xpath =
            "//a[@class='btn btn-default check_out']")
    WebElement proceedToCheckoutButton;

    @FindBy(xpath =
            "//u[text()='Register / Login']")
    WebElement registerLoginLink;

    public void addProductToCart() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                addToCartButton));

        scrollToElement(addToCartButton);

        jsClick(addToCartButton);
    }

    public void continueShopping() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                continueShoppingButton));

        jsClick(continueShoppingButton);
    }

    public void openCart() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                cartButton));

        jsClick(cartButton);
    }

    public void proceedToCheckout() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                proceedToCheckoutButton));

        scrollToElement(
                proceedToCheckoutButton);

        jsClick(
                proceedToCheckoutButton);
    }

    public boolean isRegisterLoginVisible() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                registerLoginLink));

        return registerLoginLink.isDisplayed();
    }
}