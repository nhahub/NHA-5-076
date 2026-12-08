package testing;

import com.opencart.pages.ForgottenPasswordPage;
import com.opencart.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ForgottenPasswordTest extends BaseTest {

    private ForgottenPasswordPage openForgottenPassword() {
        ForgottenPasswordPage page = new HomePage(driver).goToLogin().goToForgottenPassword();
        Assert.assertTrue(page.isOpened(), "Forgotten Password page did not open");
        return page;
    }

    @Test
    public void existingEmailShowsSuccessMessage() {
        ForgottenPasswordPage page = openForgottenPassword();

        page.submitEmail("tester123@gmail.com");

        String msg = page.getSuccessMessage();
        Assert.assertTrue(msg.contains("confirmation link has been sent"),
                "Success message not shown. Actual: " + msg);
    }

    @Test
    public void unknownEmailShowsWarning() {
        ForgottenPasswordPage page = openForgottenPassword();

        page.submitEmail("nobody999@test.com");

        String msg = page.getDangerMessage();
        Assert.assertTrue(msg.contains("not found in our records"),
                "Warning not shown. Actual: " + msg);
    }

    @Test
    public void emptyEmailShowsError() {
        ForgottenPasswordPage page = openForgottenPassword();

        page.submitEmail("");

        String msg = page.getDangerMessage();
        Assert.assertFalse(msg.isEmpty(), "Error not shown for empty email");
    }
}