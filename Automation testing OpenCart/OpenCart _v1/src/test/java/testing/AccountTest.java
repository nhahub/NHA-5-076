package testing;

import com.opencart.pages.AccountPage;
import com.opencart.pages.EditAccountPage;
import com.opencart.pages.LogoutPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountTest extends BaseTest {

    @Test
    public void testMyAccountPageLoads() {
        AccountPage account = loginAsValidUser();
        Assert.assertEquals(account.getHeading(), "My Account");
    }

    @Test
    public void testLogout() {
        AccountPage account = loginAsValidUser();
        LogoutPage logout = account.logout();
        Assert.assertEquals(logout.getHeading(), "Account Logout");
    }

    @Test
    public void testEditAccountName() {
        AccountPage account = loginAsValidUser();
        EditAccountPage edit = account.goToEditAccount();
        Assert.assertEquals(edit.getHeading(), "My Account Information");

        edit.changeFirstName("tester");
        Assert.assertTrue(edit.getSuccessMessage().contains("Success"));
    }
}