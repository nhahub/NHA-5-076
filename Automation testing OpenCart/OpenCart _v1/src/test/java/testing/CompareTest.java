package testing;

import com.opencart.pages.ComparePage;
import com.opencart.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CompareTest extends BaseTest {

    @Test
    public void addProductToCompareShowsSuccessMessage() {
        HomePage home = new HomePage(driver);
        home.addToCompare("MacBook");

        String msg = home.getCompareSuccessText("MacBook");
        Assert.assertTrue(msg.contains("Success: You have added"),
                "Success message not shown. Actual: " + msg);
    }

    @Test
    public void twoProductsAppearOnComparePage() {
        HomePage home = new HomePage(driver);
        home.addToCompare("MacBook");
        home.addToCompare("iPhone");

        ComparePage compare = home.goToCompareFromAlert();

        Assert.assertTrue(compare.isOpened(), "Compare page did not open");
        List<String> names = compare.getProductNames();
        Assert.assertEquals(names.size(), 2, "Expected 2 products. Actual: " + names);
        Assert.assertTrue(names.contains("MacBook"), "MacBook missing: " + names);
        Assert.assertTrue(names.contains("iPhone"), "iPhone missing: " + names);
    }

    @Test
    public void removeMacBookKeepsIphone() {
        HomePage home = new HomePage(driver);
        home.addToCompare("MacBook");
        home.addToCompare("iPhone");
        ComparePage compare = home.goToCompareFromAlert();

        compare.removeProduct("MacBook");

        List<String> after = compare.getProductNames();
        Assert.assertEquals(after.size(), 1, "Expected 1 product. Actual: " + after);
        Assert.assertFalse(after.contains("MacBook"), "MacBook should be removed");
        Assert.assertTrue(after.contains("iPhone"), "iPhone should remain");
    }

    @Test
    public void removeIphoneKeepsMacBook() {
        HomePage home = new HomePage(driver);
        home.addToCompare("MacBook");
        home.addToCompare("iPhone");
        ComparePage compare = home.goToCompareFromAlert();

        compare.removeProduct("iPhone");

        List<String> after = compare.getProductNames();
        Assert.assertEquals(after.size(), 1, "Expected 1 product. Actual: " + after);
        Assert.assertFalse(after.contains("iPhone"), "iPhone should be removed");
        Assert.assertTrue(after.contains("MacBook"), "MacBook should remain");
    }

    @Test
    public void removeBothProductsFromComparePage() {
        HomePage home = new HomePage(driver);
        home.addToCompare("MacBook");
        home.addToCompare("iPhone");
        ComparePage compare = home.goToCompareFromAlert();

        compare.removeAllProducts();

        Assert.assertEquals(compare.getProductCount(), 0,
                "Compare list should be empty");
    }

    @Test
    public void addOneProductToCartFromComparePage() {
        HomePage home = new HomePage(driver);
        home.addToCompare("MacBook");
        home.addToCompare("iPhone");
        ComparePage compare = home.goToCompareFromAlert();

        String msg = compare.addToCart("MacBook");

        Assert.assertTrue(msg.contains("Success: You have added"),
                "Add to cart failed. Actual: " + msg);
        Assert.assertTrue(msg.contains("shopping cart"),
                "Message should mention shopping cart. Actual: " + msg);
    }

    @Test
    public void addBothProductsToCartFromComparePage() {
        HomePage home = new HomePage(driver);
        home.addToCompare("MacBook");
        home.addToCompare("iPhone");
        ComparePage compare = home.goToCompareFromAlert();

        String first = compare.addToCart("MacBook");
        String second = compare.addToCart("iPhone");

        Assert.assertTrue(first.contains("MacBook"), "Actual: " + first);
        Assert.assertTrue(second.contains("iPhone"), "Actual: " + second);
    }

    @Test
    public void removeOneThenAddRemainingToCart() {
        HomePage home = new HomePage(driver);
        home.addToCompare("MacBook");
        home.addToCompare("iPhone");
        ComparePage compare = home.goToCompareFromAlert();

        compare.removeProduct("MacBook");
        String msg = compare.addToCart("iPhone");

        Assert.assertTrue(msg.contains("iPhone"), "Actual: " + msg);
        Assert.assertFalse(compare.getProductNames().contains("MacBook"),
                "MacBook should not be on compare page");
    }
}