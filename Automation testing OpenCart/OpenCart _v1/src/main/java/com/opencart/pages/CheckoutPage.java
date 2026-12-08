package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage extends BasePage {
    private final By useExistingRadio = By.cssSelector("input[name='shipping_existing'][value='1']");
    private final By addressSelect    = By.id("input-shipping-address");
    private final By addressAlert     = By.cssSelector("#alert .alert-success");
    private final By heading           = By.cssSelector("#content h1");
    private final By shippingChoose    = By.id("button-shipping-methods");
    private final By shippingRadio     = By.cssSelector("#form-shipping-method input[name='shipping_method']");
    private final By shippingContinue  = By.id("button-shipping-method");
    private final By paymentChoose     = By.id("button-payment-methods");
    private final By paymentRadio      = By.cssSelector("#form-payment-method input[name='payment_method']");
    private final By paymentContinue   = By.id("button-payment-method");
    private final By confirmBtn        = By.id("button-confirm");
    private final By shippingInput     = By.id("input-shipping-method");
    private final By paymentInput      = By.id("input-payment-method");
    private final By modalShipping     = By.id("modal-shipping");
    private final By modalPayment      = By.id("modal-payment");
    private final By confirmAny         = By.cssSelector("#checkout-payment button.btn-primary");
    private final By shippingModalShown = By.cssSelector("#modal-shipping.show");
    private final By paymentModalShown  = By.cssSelector("#modal-payment.show");
    private final By newAddressRadio = By.cssSelector("input[name='shipping_existing'][value='0']");
    private final By shipFirstName   = By.id("input-shipping-firstname");
    private final By shipLastName    = By.id("input-shipping-lastname");
    private final By shipAddress1    = By.id("input-shipping-address-1");
    private final By shipCity        = By.id("input-shipping-city");
    private final By shipPostcode    = By.id("input-shipping-postcode");
    private final By shipZone        = By.id("input-shipping-zone");
    private final By saveAddressBtn  = By.id("button-shipping-address");


    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage open(String baseUrl) {
        driver.get(baseUrl + "index.php?route=checkout/checkout&language=en-gb");
        waitVisible(heading);
        waitVisible(shippingChoose);
        return this;
    }

    public String getHeading() {
        return getText(heading);
    }

    public void chooseShippingMethod() {
        click(shippingChoose);
        wait.until(ExpectedConditions.visibilityOfElementLocated(shippingModalShown));
        click(shippingRadio);
        click(shippingContinue);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalShipping));
        wait.until(d -> !d.findElement(shippingInput).getAttribute("value").isEmpty());
    }
    public void choosePaymentMethod() {
        click(paymentChoose);
        wait.until(ExpectedConditions.visibilityOfElementLocated(paymentModalShown));
        click(paymentRadio);
        click(paymentContinue);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalPayment));
        wait.until(d -> !d.findElement(paymentInput).getAttribute("value").isEmpty());
    }

    public boolean isConfirmEnabled() {
        return waitVisible(confirmAny).isEnabled();
    }

    public void confirmOrder() {
        click(confirmBtn);
    }
    public void selectExistingAddress() {
        WebElement radio = wait.until(ExpectedConditions.presenceOfElementLocated(useExistingRadio));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radio);

        WebElement select = wait.until(ExpectedConditions.visibilityOfElementLocated(addressSelect));
        org.openqa.selenium.support.ui.Select dropdown = new org.openqa.selenium.support.ui.Select(select);
        if (dropdown.getOptions().size() > 1) {
            dropdown.selectByIndex(1);   // أول عنوان حقيقي (الاختيار 0 هو "Please Select")
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressAlert));  // استني رسالة "changed shipping address"
    }
    public String getSuccessHeading() {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(heading, "Your order has been placed"));
        return getText(heading);
    }
    public void fillNewAddress(String first, String last, String address, String city, String postcode) {
        WebElement radio = wait.until(ExpectedConditions.presenceOfElementLocated(newAddressRadio));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radio);

        type(shipFirstName, first);
        type(shipLastName, last);
        type(shipAddress1, address);
        type(shipCity, city);
        type(shipPostcode, postcode);

        wait.until(d -> new Select(d.findElement(shipZone)).getOptions().size() > 1);
        new Select(driver.findElement(shipZone)).selectByIndex(1);

        click(saveAddressBtn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressAlert));
    }
}