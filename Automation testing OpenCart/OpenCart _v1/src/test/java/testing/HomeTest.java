package testing;

import com.opencart.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    @Test
    public void testHomePageTitle() {
        System.out.println("Title is: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().length() > 0);
    }
    @Test
    public void testNavigateToLogin() {
        HomePage home = new HomePage(driver);
        home.goToLogin();
        Assert.assertTrue(driver.getCurrentUrl().contains("account/login"));
    }
}
