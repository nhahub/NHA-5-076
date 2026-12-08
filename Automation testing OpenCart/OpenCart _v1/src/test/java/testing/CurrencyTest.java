package testing;

import com.opencart.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CurrencyTest extends BaseTest {

    // Unicode escapes عشان رموز العملة ما تبوظش لو encoding الملف مختلف
    private static final String EURO = "\u20AC";   // €
    private static final String POUND = "\u00A3";  // £

    @Test
    public void changeCurrencyToEuro() {
        HomePage home = new HomePage(driver);

        home.changeCurrency("EUR", EURO);

        Assert.assertEquals(home.getCurrencySymbol(), EURO, "Currency symbol not changed");
        String price = home.getProductPrice("MacBook");
        Assert.assertTrue(price.contains(EURO), "Price should contain euro. Actual: " + price);
        Assert.assertFalse(price.contains("$"), "Price should not contain dollar. Actual: " + price);
    }

    @Test
    public void changeCurrencyToPound() {
        HomePage home = new HomePage(driver);

        home.changeCurrency("GBP", POUND);

        Assert.assertEquals(home.getCurrencySymbol(), POUND, "Currency symbol not changed");
        String price = home.getProductPrice("MacBook");
        Assert.assertTrue(price.contains(POUND), "Price should contain pound. Actual: " + price);
        Assert.assertFalse(price.contains("$"), "Price should not contain dollar. Actual: " + price);
    }

    @Test
    public void switchBackToDollarRestoresOriginalPrice() {
        HomePage home = new HomePage(driver);
        String originalPrice = home.getProductPrice("MacBook");   // $602.00

        home.changeCurrency("EUR", EURO);
        home.changeCurrency("USD", "$");

        Assert.assertEquals(home.getCurrencySymbol(), "$", "Currency symbol not restored");
        Assert.assertEquals(home.getProductPrice("MacBook"), originalPrice,
                "Price should return to the original USD price");
    }
    @Test
    public void switchBetweenAllCurrencies() {
        HomePage home = new HomePage(driver);

        home.changeCurrency("EUR", EURO);
        Assert.assertTrue(home.getProductPrice("MacBook").contains(EURO), "EUR price wrong");

        home.changeCurrency("GBP", POUND);
        Assert.assertTrue(home.getProductPrice("MacBook").contains(POUND), "GBP price wrong");

        home.changeCurrency("USD", "$");
        Assert.assertTrue(home.getProductPrice("MacBook").contains("$"), "USD price wrong");
    }

    @Test
    public void selectedCurrencyStaysAfterRefresh() {
        HomePage home = new HomePage(driver);

        home.changeCurrency("GBP", POUND);
        driver.navigate().refresh();

        Assert.assertEquals(home.getCurrencySymbol(), POUND, "Currency lost after refresh");
        Assert.assertTrue(home.getProductPrice("MacBook").contains(POUND),
                "Price should still be in pound after refresh");
    }
}