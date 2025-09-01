package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ScreenshotUtil;
import utils.TestDataWriter;
import utils.UserData;

import java.io.IOException;
import java.lang.reflect.Method;

public class BaseTest {
    protected WebDriver driver;

    @BeforeTest
    public void beforeTest() {
        System.out.println("Test started...");
    }

    @BeforeMethod
    public void setUp(Method method) {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        System.out.println("Starting test: " + method.getName());
    }

    protected void loginWithStoredUser() throws IOException {
        UserData user = TestDataWriter.readUserData();
        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickOnLoginIcon();
        loginPage.typeEmail(user.getEmail());
        loginPage.typePassword(user.getPassword());
        loginPage.clickOnRememberMe();
        loginPage.clickOnLoginButton();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            System.out.println("Test failed: " + result.getName());
            System.out.println("Error: " + result.getThrowable());
            try {
                String screenshotPath = ScreenshotUtil.capture(driver, result.getName());
                System.out.println("Screenshot saved at: " + screenshotPath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            System.out.println("Test passed: " + result.getName());
        } else if (result.getStatus() == ITestResult.SKIP) {
            System.out.println("Test skipped: " + result.getName());
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @AfterTest
    public void afterTest() {
        System.out.println("Test execution completed.");
    }
}
