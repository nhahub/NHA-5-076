package testing;

import com.opencart.pages.HomePage;
import com.opencart.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    @Test
    public void testValidRegistration() {
        String uniqueEmail = "tester" + System.currentTimeMillis() + "@gmail.com";

        RegisterPage registerPage = new HomePage(driver).goToRegister();
        registerPage.register("Tester", "Member", uniqueEmail, "Test@12345", true);

        Assert.assertEquals(registerPage.getSuccessHeading(), "Your Account Has Been Created!");
    }

    @Test
    public void testRegisterWithoutAgree() {
        String uniqueEmail = "tester" + System.currentTimeMillis() + "@gmail.com";

        RegisterPage registerPage = new HomePage(driver).goToRegister();
        registerPage.register("Tester", "Member", uniqueEmail, "Test@12345", false);

        Assert.assertTrue(registerPage.isErrorDisplayed(), "Error should be displayed");
    }
}