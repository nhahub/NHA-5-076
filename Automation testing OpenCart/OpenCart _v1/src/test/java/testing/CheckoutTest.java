package testing;

import com.opencart.pages.CheckoutPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void testPlaceOrderWithExistingAddress() {
        loginAsValidUser();
        addIphoneToCart();

        CheckoutPage checkout = new CheckoutPage(driver).open(BASE_URL);
        checkout.selectExistingAddress();
        checkout.chooseShippingMethod();
        checkout.choosePaymentMethod();
        checkout.confirmOrder();

        Assert.assertEquals(checkout.getSuccessHeading(), "Your order has been placed!");
    }

    @Test
    public void testConfirmDisabledWithoutShippingAndPayment() {
        loginAsValidUser();
        addIphoneToCart();

        CheckoutPage checkout = new CheckoutPage(driver).open(BASE_URL);
        Assert.assertFalse(checkout.isConfirmEnabled(), "Confirm should be disabled");
    }
    @Test
    public void testPlaceOrderWithNewAddress() {
        loginAsValidUser();
        addIphoneToCart();

        CheckoutPage checkout = new CheckoutPage(driver).open(BASE_URL);
        checkout.fillNewAddress("Tester", "Member", "10 Downing Street", "London", "SW1A 2AA");
        checkout.chooseShippingMethod();
        checkout.choosePaymentMethod();
        checkout.confirmOrder();

        Assert.assertEquals(checkout.getSuccessHeading(), "Your order has been placed!");
    }
}