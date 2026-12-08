package testing;

import com.opencart.pages.HomePage;
import com.opencart.pages.SearchResultPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test
    public void testSearchExistingProduct() {
        SearchResultPage results = new HomePage(driver).search("iPhone");
        Assert.assertTrue(results.getResultsCount() > 0, "Should return results");
        Assert.assertTrue(results.getFirstProductName().toLowerCase().contains("iphone"));
    }

    @Test
    public void testSearchNonExistingProduct() {
        SearchResultPage results = new HomePage(driver).search("zzzz");
        Assert.assertEquals(results.getResultsCount(), 0);
    }
}