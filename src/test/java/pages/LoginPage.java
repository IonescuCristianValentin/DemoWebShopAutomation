package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    private final By loginIcon = By.className("ico-login");
    private final By emailField = By.id("Email");
    private final By passwordField = By.id("Password");
    private final By rememberMeCheckbox = By.id("RememberMe");
    private final By loginButton = By.className("login-button");
    private final By accountEmail = By.cssSelector("a.account");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickOnLoginIcon() {
        driver.findElement(loginIcon).click();
    }

    public void typeEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void typePassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickOnRememberMe() {
        driver.findElement(rememberMeCheckbox).click();
    }

    public void clickOnLoginButton() {
        driver.findElement(loginButton).click();
    }

    public String getLoggedInUserEmail() {
        return driver.findElement(accountEmail).getText();
    }
}
