package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    private By registerLink = By.className("ico-register");
    private By genderMaleRadio = By.id("gender-male");
    private By firstNameField = By.id("FirstName");
    private By lastNameField = By.id("LastName");
    private By emailField = By.id("Email");
    private By passwordField = By.id("Password");
    private By confirmPasswordField = By.id("ConfirmPassword");
    private By registerButton = By.id("register-button");
    private By continueButton = By.className("register-continue-button");
    private By logoutLink = By.className("ico-logout");
    private By resultText = By.className("result");

    public void clickOnRegister() {
        driver.findElement(registerLink).click();
    }

    public void selectGender() {
        driver.findElement(genderMaleRadio).click();
    }

    public void typeFirstName(String firstName) {
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void typeLastName(String lastName) {
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void typeEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void typePasword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void typeConfirmPasword(String confirmPassword) {
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
    }

    public void clickOnRegisterButton() {
        driver.findElement(registerButton).click();
    }

    public void clickOnContinueButton() {
        driver.findElement(continueButton).click();
    }

    public void clickOnLogout() {
        driver.findElement(logoutLink).click();
    }

    public String getRegistrationResultText() {
        return driver.findElement(resultText).getText();
    }

    public boolean isRegistrationSuccessUrl() {
        return driver.getCurrentUrl().contains("registerresult/1");
    }
}
