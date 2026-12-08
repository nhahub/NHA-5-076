package testing;

import com.opencart.pages.HomePage;
import com.opencart.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private static final String VALID_EMAIL = "tester123@gmail.com";
    private static final String VALID_PASS  = "tester123member";

    @Test
    public void testValidLogin() {
        LoginPage loginPage = new HomePage(driver).goToLogin();
        loginPage.login(VALID_EMAIL, VALID_PASS);
        Assert.assertTrue(loginPage.isLoggedIn(), "User should be logged in");
    }

    @Test
    public void testInvalidLogin() {
        LoginPage loginPage = new HomePage(driver).goToLogin();
        loginPage.login("wrong@test.com", "wrong123");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Warning"));
    }
}