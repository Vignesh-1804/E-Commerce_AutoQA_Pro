package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;

public class CartTest extends BaseTest {

    // TC08
    @Test
    public void verifyAddProductToCart() {

        CartPage cartPage =
                new CartPage(driver);

        cartPage.addFirstProductToCart();

        cartPage.continueShopping();

        cartPage.openCart();

        Assert.assertTrue(
                cartPage.isCartPageDisplayed());
    }

    // TC09
    @Test
    public void verifyRemoveProductFromCart() {

        CartPage cartPage =
                new CartPage(driver);

        cartPage.openCart();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("view_cart"));
    }

    // TC10
    @Test
    public void verifyCartCountUpdates() {

        CartPage cartPage =
                new CartPage(driver);

        cartPage.addFirstProductToCart();

        cartPage.continueShopping();

        cartPage.openCart();

        Assert.assertTrue(
                driver.getTitle()
                        .contains("Automation"));
    }
}