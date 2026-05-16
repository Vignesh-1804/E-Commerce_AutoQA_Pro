// LoginDataProvider.java

package dataproviders;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][]{

                // Valid Login
                {"validuser@gmail.com", "valid123"},

                // Invalid Password
                {"validuser@gmail.com", "wrong123"},

                // Invalid Email
                {"wronguser@gmail.com", "valid123"},

                // Empty Credentials
                {"", ""}
        };
    }
}