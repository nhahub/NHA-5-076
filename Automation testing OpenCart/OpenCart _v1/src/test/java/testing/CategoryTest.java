package testing;

import com.opencart.pages.CategoryPage;
import com.opencart.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CategoryTest extends BaseTest {

    @Test
    public void testOpenDesktopsCategory() {
        CategoryPage category = new HomePage(driver).goToDesktops();
        Assert.assertEquals(category.getHeading(), "Desktops");
        Assert.assertTrue(category.getProductsCount() > 0);
    }
    @Test
    public void testOpenDesktopsFromMenu() {
        CategoryPage category = new HomePage(driver).openDesktopsFromMenu();
        Assert.assertEquals(category.getHeading(), "Desktops");
        Assert.assertTrue(category.getProductsCount() > 0);
    }
    @Test
    public void testSortByNameAscending() {
        CategoryPage category = new HomePage(driver).goToDesktops();
        category.sortBy("Name (A - Z)");

        List<String> actual = category.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected, String.CASE_INSENSITIVE_ORDER);
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void testSortByPriceLowToHigh() {
        CategoryPage category = new HomePage(driver).goToDesktops();
        category.sortBy("Price (Low > High)");

        List<Double> actual = category.getPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected);
    }
}