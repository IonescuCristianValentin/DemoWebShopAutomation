package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RegisterPage;
import utils.TestDataWriter;
import utils.UserData;
import java.io.IOException;

public class RegisterTest extends BaseTest {

    private String firstName = "Ionescu";
    private String lastName = "Cristian";
    private String password = "DemoWebShop";

    private RegisterPage registerPage;

    @BeforeMethod
    public void setUpTest() {
        registerPage = new RegisterPage(driver);
    }

    @Test
    public void userCanRegisterSuccessfully() throws IOException {
        Assert.assertEquals(driver.getTitle(), "Demo Web Shop", "Page title is not as expected");
        registerPage.clickOnRegister();
        registerPage.selectGender();
        registerPage.typeFirstName(firstName);
        registerPage.typeLastName(lastName);

        String uniqueEmail = "automation" + System.currentTimeMillis() + "@example.com";

        registerPage.typeEmail(uniqueEmail);
        registerPage.typePasword(password);
        registerPage.typeConfirmPasword(password);

        registerPage.clickOnRegisterButton();
        assertRegistrationSuccess();

        UserData user = new UserData(uniqueEmail, password);
        TestDataWriter.saveUserData(user);

        registerPage.clickOnContinueButton();
        registerPage.clickOnLogout();
    }

    private void assertRegistrationSuccess() {
        Assert.assertTrue(registerPage.getRegistrationResultText().contains("Your registration completed"));
        Assert.assertTrue(registerPage.isRegistrationSuccessUrl());
    }
}
