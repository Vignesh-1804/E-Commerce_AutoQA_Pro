package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;

public class ProductTest extends BaseTest {

    // TC05
    @Test
    public void verifyProductSearch() {

        ProductPage productPage =
                new ProductPage(driver);

        productPage.searchProduct(
                "Blue Top");

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Blue Top"));
    }

    // TC06
    @Test
    public void verifyCategoryNavigation() {

        ProductPage productPage =
                new ProductPage(driver);

        productPage.openProductsPage();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("products"));
    }

    // TC07
    @Test
    public void verifyProductDetails() {

        ProductPage productPage =
                new ProductPage(driver);

        productPage.searchProduct(
                "Tshirt");

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Rs."));
    }
}