package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import tests.BaseTest;

import java.time.Duration;
import java.util.List;

public class CheckoutPage extends BaseTest {
    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(3000));
    }

    private By billingCountry = By.id("BillingNewAddress_CountryId");
    private By billingStateProvince = By.id("BillingNewAddress_StateProvinceId");
    private By billingCity = By.id("BillingNewAddress_City");
    private By billingAddress1 = By.id("BillingNewAddress_Address1");
    private By billingZipPostalCode = By.id("BillingNewAddress_ZipPostalCode");
    private By billingPhoneNumber = By.id("BillingNewAddress_PhoneNumber");

    private By billingContinueButton = By.xpath("//input[@title='Continue' and @onclick='Billing.save()']");
    private By shippingAddressContinueButton = By.xpath("//input[@class='button-1 new-address-next-step-button' and @onclick='Shipping.save()']");
    private By shippingMethodContinueButton = By.xpath("//input[@class='button-1 shipping-method-next-step-button' and @onclick='ShippingMethod.save()']");
    private By paymentMethodContinueButton = By.xpath("//input[@class='button-1 payment-method-next-step-button' and @onclick='PaymentMethod.save()']");
    private By paymentInfoContinueButton = By.xpath("//input[@class='button-1 payment-info-next-step-button' and @onclick='PaymentInfo.save()']");
    private By confirmOrderButton = By.xpath("//input[@class='button-1 confirm-order-next-step-button' and @onclick='ConfirmOrder.save()']");

    public void fillBillingAddress(String country,
                                   String city, String address1, String zip, String phone, String state) {
        List<WebElement> addressDropdown = driver.findElements(By.id("billing-address-select"));
        if (!addressDropdown.isEmpty() && addressDropdown.get(0).isDisplayed()) {
            Select select = new Select(addressDropdown.get(0));
            String selectedValue = select.getFirstSelectedOption().getAttribute("value");

            if (!selectedValue.isEmpty()) {
                WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(billingContinueButton));
                try {
                    btn.click();
                } catch (WebDriverException e) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
                }
                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("billing-please-wait")));
                return;
            }
        }

        wait.until(ExpectedConditions.elementToBeClickable(billingCountry));
        Select countryDropdown = new Select(driver.findElement(billingCountry));
        countryDropdown.selectByVisibleText(country);

        wait.until(driver -> {
            Select stateDropdown = new Select(driver.findElement(billingStateProvince));
            return stateDropdown.getOptions().stream()
                    .anyMatch(option -> option.getText().equals(state));
        });

        wait.until(ExpectedConditions.visibilityOfElementLocated(billingCity));
        driver.findElement(billingCity).clear();
        driver.findElement(billingCity).sendKeys(city);

        wait.until(ExpectedConditions.visibilityOfElementLocated(billingAddress1));
        driver.findElement(billingAddress1).clear();
        driver.findElement(billingAddress1).sendKeys(address1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(billingZipPostalCode));
        driver.findElement(billingZipPostalCode).clear();
        driver.findElement(billingZipPostalCode).sendKeys(zip);

        wait.until(ExpectedConditions.visibilityOfElementLocated(billingPhoneNumber));
        driver.findElement(billingPhoneNumber).clear();
        driver.findElement(billingPhoneNumber).sendKeys(phone);

        wait.until(ExpectedConditions.elementToBeClickable(billingContinueButton));
        driver.findElement(billingContinueButton).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("billing-please-wait")));
    }

    public void continueFromShippingAddress() {
        By shippingPleaseWait = By.id("shipping-please-wait");

        wait.until(ExpectedConditions.invisibilityOfElementLocated(shippingPleaseWait));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(shippingAddressContinueButton));

        try {
            btn.click();
        } catch (WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(shippingMethodContinueButton));
    }

    public void continueFromShippingMethod() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(shippingMethodContinueButton));

        try {
            btn.click();
        } catch (WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(paymentMethodContinueButton));
    }

    public void continueFromPaymentMethod() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(paymentMethodContinueButton));

        try {
            btn.click();
        } catch (WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(paymentInfoContinueButton));
    }

    public void continueFromPaymentInfo() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(paymentInfoContinueButton));

        try {
            btn.click();
        } catch (WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmOrderButton));
    }

    public void confirmOrder() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton));

        try {
            btn.click();
        } catch (WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }
    }
}
