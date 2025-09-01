package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AddToCartPage;
import pages.CartPage;
import pages.CheckoutPage;

import java.io.IOException;
import java.time.Duration;

public class CheckoutTest extends BaseTest {
    private AddToCartPage addToCartPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() throws IOException {
        loginWithStoredUser();
        addToCartPage = new AddToCartPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void completeCheckoutFlow() {
        System.out.println("Starting checkout flow test");

        System.out.println("Navigating to desktops");
        addToCartPage.navigateToDesktops();

        System.out.println("Selecting product");
        addToCartPage.selectProduct();

        System.out.println("Adding product to cart");
        addToCartPage.addToCart();

        System.out.println("Going to cart");
        addToCartPage.goToCart();

        System.out.println("Checking terms of service");
        cartPage.checkTermsOfService();

        System.out.println("Clicking on checkout");
        cartPage.clickOnCheckout();

        System.out.println("Filling billing address");
        checkoutPage.fillBillingAddress(
                "United States",
                "Birmingham",
                "1234 Elm Street",
                "35203",
                "205-555-1234",
                "Alabama"
        );

        System.out.println("Continuing from shipping address");
        checkoutPage.continueFromShippingAddress();

        System.out.println("Continuing from shipping method");
        checkoutPage.continueFromShippingMethod();

        System.out.println("Continuing from payment method");
        checkoutPage.continueFromPaymentMethod();

        System.out.println("Continuing from payment info");
        checkoutPage.continueFromPaymentInfo();

        System.out.println("Confirming order");
        checkoutPage.confirmOrder();

        By orderSuccessTitle = By.cssSelector("div.title strong");
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccessTitle));

        String actualText = driver.findElement(orderSuccessTitle).getText();
        System.out.println("Verifying order success message: " + actualText);
        Assert.assertEquals(actualText, "Your order has been successfully processed!");
    }
}
