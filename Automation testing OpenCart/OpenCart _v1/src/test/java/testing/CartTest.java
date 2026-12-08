package testing;

import com.opencart.pages.CartPage;
import com.opencart.pages.HomePage;
import com.opencart.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void testAddToCart() {
        ProductPage product = new HomePage(driver).search("iPhone").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart2() {
        ProductPage product = new HomePage(driver).search("MacBook").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart3() {
        ProductPage product = new HomePage(driver).search("iMac").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart4() {
        ProductPage product = new HomePage(driver).search("HP LP3065").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart5() {
        ProductPage product = new HomePage(driver).search("MacBook Air").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart6() {
        ProductPage product = new HomePage(driver).search("MacBook Pro").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart7() {
        ProductPage product = new HomePage(driver).search("Sony VAIO").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart8() {
        ProductPage product = new HomePage(driver).search("Samsung SyncMaster 941BW").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart9() {
        ProductPage product = new HomePage(driver).search("Samsung Galaxy Tab 10.1").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart10() {
        ProductPage product = new HomePage(driver).search("HTC Touch HD").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart11() {
        ProductPage product = new HomePage(driver).search("Palm Treo Pro").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart12() {
        ProductPage product = new HomePage(driver).search("Nikon D300").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart13() {
        ProductPage product = new HomePage(driver).search("iPod Classic").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart14() {
        ProductPage product = new HomePage(driver).search("iPod Nano").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }
    @Test
    public void testAddToCart15() {
        ProductPage product = new HomePage(driver).search("iPod Shuffle").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }

    @Test
    public void testAddToCart16() {
        ProductPage product = new HomePage(driver).search(" iPod Touch").openFirstProduct();
        product.addToCart();
        Assert.assertTrue(product.getSuccessMessage().contains("Success"));

        CartPage cart = new CartPage(driver).open(BASE_URL);
        Assert.assertEquals(cart.getItemsCount(), 1);
    }











    @Test
    public void testRemoveFromCart() {
        ProductPage product = new HomePage(driver).search("iPhone").openFirstProduct();
        product.addToCart();
        product.getSuccessMessage();

        CartPage cart = new CartPage(driver).open(BASE_URL);
        cart.removeFirstItem();
        Assert.assertTrue(cart.isCartEmpty());
    }
}