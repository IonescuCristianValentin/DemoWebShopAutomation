package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddToCartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By computersMenu = By.linkText("Computers");
    private final By desktopSubmenu = By.linkText("Desktops");
    private final By productLink = By.linkText("Build your own expensive computer");
    private final By addToCartButton = By.id("add-to-cart-button-74");
    private final By notification = By.id("bar-notification");
    private final By cartLink = By.className("cart-label");

    public AddToCartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateToDesktops() {
        driver.findElement(computersMenu).click();
        driver.findElement(desktopSubmenu).click();
    }

    public void selectProduct() {
        driver.findElement(productLink).click();
    }

    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(notification));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartLink));
        WebElement element = driver.findElement(cartLink);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
}
