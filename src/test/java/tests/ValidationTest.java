package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ValidationPage;

public class ValidationTest extends BaseTest {

    // TC13
    @Test
    public void verifyEmptyFieldValidation() {

        ValidationPage validationPage =
                new ValidationPage(driver);

        validationPage.submitEmptyRegistration();

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Signup"));
    }

    // TC14
    @Test
    public void verifyInvalidEmailValidation() {

        ValidationPage validationPage =
                new ValidationPage(driver);

        validationPage.enterInvalidEmail(
                "invalidemail");

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("email"));
    }
}