package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AddToCartPage;
import java.io.IOException;

public class AddToCartTest extends BaseTest {
    private AddToCartPage addToCart;

    @BeforeMethod
    public void setUpTest() throws IOException {
        loginWithStoredUser();
        addToCart = new AddToCartPage(driver);
    }

    @Test
    public void userCanAddProductToCart() {
        addToCart.navigateToDesktops();
        addToCart.selectProduct();
        addToCart.addToCart();
        addToCart.goToCart();

        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("Demo Web Shop. Shopping Cart"), "Cart page not displayed");
    }
}
