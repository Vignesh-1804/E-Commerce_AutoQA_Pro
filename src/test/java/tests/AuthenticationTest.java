
package tests;
import base.BaseTest;
import dataproviders.LoginDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;
public class AuthenticationTest extends BaseTest {
    // TC01
    @Test(dataProvider = "loginData", dataProviderClass = LoginDataProvider.class)
    public void verifySuccessfulLogin(String email, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        Assert.assertTrue(driver.getTitle().contains("Automation"));
    }
    // TC02
    @Test
    public void verifyInvalidPasswordLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("valid@gmail.com", "wrong123");
        Assert.assertTrue(driver.getPageSource().contains("incorrect"));
    }
    // TC03
    @Test
    public void verifyLogoutFunctionality() {
        HomePage homePage = new HomePage(driver);
        homePage.openLoginPage();
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }
    // TC04
    @Test
    public void verifyNewUserRegistration() {
        RegisterPage registerPage = new RegisterPage(driver);
        String uniqueEmail = "tharu" + System.currentTimeMillis() + "@gmail.com";
        registerPage.registerUser("Tharunis", uniqueEmail);
        Assert.assertTrue(registerPage.isRegistrationPageDisplayed());
    }
}