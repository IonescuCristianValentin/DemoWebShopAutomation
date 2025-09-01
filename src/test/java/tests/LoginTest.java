package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.TestDataWriter;
import utils.UserData;
import java.io.IOException;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void setUpTest() {
        loginPage = new LoginPage(driver);
    }

    @Test
    public void userCanLoginSuccessfully() throws IOException {
        UserData user = TestDataWriter.readUserData();
        String email = user.getEmail();
        String password = user.getPassword();

        System.out.println("Starting login test with user: " + email);

        loginPage.clickOnLoginIcon();
        loginPage.typeEmail(email);
        loginPage.typePassword(password);
        loginPage.clickOnRememberMe();
        loginPage.clickOnLoginButton();

        String actualEmail = loginPage.getLoggedInUserEmail();
        System.out.println("Email from test data: " + email);
        System.out.println("Email displayed in UI: " + actualEmail);

        Assert.assertEquals(actualEmail, email, "Email from UI does not match the test data");

        System.out.println("Login test passed successfully.");
    }
}
