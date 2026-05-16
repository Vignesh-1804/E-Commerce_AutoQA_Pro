package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath =
            "(//a[contains(text(),'Add to cart')])[1]")
    WebElement firstAddToCartButton;

    @FindBy(xpath = "//button[text()='Continue Shopping']")
    WebElement continueShoppingButton;

    @FindBy(xpath = "//a[text()=' Cart']")
    WebElement cartButton;
    @FindBy(xpath = "//li[text()='Shopping Cart']")
    WebElement shoppingCartText;

    public boolean isCartPageDisplayed() {

        return shoppingCartText.isDisplayed();
    }

    public void addFirstProductToCart() {

        scrollToElement(firstAddToCartButton);

        jsClick(firstAddToCartButton);
    }

    public void continueShopping() {

        jsClick(continueShoppingButton);
    }

    public void openCart() {

        jsClick(cartButton);
    }
}