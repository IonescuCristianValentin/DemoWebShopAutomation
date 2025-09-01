package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AddToCartPage;
import pages.CartPage;

import java.io.IOException;

public class CartTest extends BaseTest{
    private AddToCartPage addToCartPage;
    private CartPage cartPage;

    @BeforeMethod
    public void setUpTest() throws IOException {
        loginWithStoredUser();
        addToCartPage = new AddToCartPage(driver);
        cartPage = new CartPage(driver);
    }

    @Test
    public void userCanProceedToCheckoutFromCart() {
        System.out.println("Test started: userCanProceedToCheckoutFromCart");

        System.out.println("Navigating to Desktops category");
        addToCartPage.navigateToDesktops();

        System.out.println("Selecting product");
        addToCartPage.selectProduct();

        System.out.println("Adding product to cart");
        addToCartPage.addToCart();

        System.out.println("Navigating to cart");
        addToCartPage.goToCart();

        System.out.println("Checking Terms of Service checkbox");
        cartPage.checkTermsOfService();

        System.out.println("Clicking on Checkout button");
        cartPage.clickOnCheckout();

        System.out.println("Test finished: userCanProceedToCheckoutFromCart");
    }
}
