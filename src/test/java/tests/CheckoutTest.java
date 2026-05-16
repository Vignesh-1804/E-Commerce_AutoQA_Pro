package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import utils.LoggerUtils;

public class CheckoutTest extends BaseTest {

    // TC11
    @Test
    public void verifyCompleteCheckoutFlow() {

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.addProductToCart();

        checkoutPage.continueShopping();

        checkoutPage.openCart();

        checkoutPage.proceedToCheckout();

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Checkout"));
    }

    // TC12
    @Test
    public void verifyCheckoutWithoutLogin() {

        LoggerUtils.logger.info(
                "Checkout Test Started");

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.addProductToCart();

        LoggerUtils.logger.info(
                "Product Added To Cart");

        checkoutPage.continueShopping();

        checkoutPage.openCart();

        LoggerUtils.logger.info(
                "Cart Opened");

        checkoutPage.proceedToCheckout();

        LoggerUtils.logger.info(
                "Checkout Clicked");

        Assert.assertTrue(
                checkoutPage
                        .isRegisterLoginVisible());

        LoggerUtils.logger.info(
                "Checkout Validation Successful");
    }
}