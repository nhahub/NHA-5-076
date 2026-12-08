package testing;

import com.opencart.pages.HomePage;
import com.opencart.pages.WishlistPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WishlistTest extends BaseTest {

    @Test
    public void testAddToWishlist() {
        loginAsValidUser();
        driver.get(BASE_URL);

        HomePage home = new HomePage(driver);
        home.addFirstProductToWishlist();
        Assert.assertTrue(home.getAlertMessage().contains("Success"));

        WishlistPage wishlist = new WishlistPage(driver).open();
        Assert.assertEquals(wishlist.getHeading(), "My Wishlist");
        Assert.assertTrue(wishlist.getItemsCount() >= 1);
    }

    @Test
    public void testRemoveFromWishlist() {
        loginAsValidUser();
        driver.get(BASE_URL);
        HomePage home = new HomePage(driver);
        home.addFirstProductToWishlist();
        home.getAlertMessage();

        WishlistPage wishlist = new WishlistPage(driver).open();
        int before = wishlist.getItemsCount();
        wishlist.removeFirstItem();
        if (before == 1) {
            Assert.assertTrue(wishlist.isEmpty());
        } else {
            Assert.assertEquals(wishlist.getItemsCount(), before - 1);
        }
    }
    @Test
    public void testWishlistRequiresLogin() {
        HomePage home = new HomePage(driver);
        home.addFirstProductToWishlist();
        Assert.assertTrue(home.getAnyAlertMessage().toLowerCase().contains("login"));
    }
}