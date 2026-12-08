
package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;

public class AccountPage extends BasePage {

    private final By heading     = By.cssSelector("#content h1");
    private final By editLink    = By.cssSelector("#content a[href*='account/edit']");
    private final By myAccountMenu = By.xpath("//i[contains(@class,'fa-user')]/parent::span");
    private final By logoutLink  = By.cssSelector("a[href*='account/logout']");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return getText(heading);
    }

    public EditAccountPage goToEditAccount() {
        click(editLink);
        return new EditAccountPage(driver);
    }

    public LogoutPage logout() {
        click(myAccountMenu);
        click(logoutLink);
        return new LogoutPage(driver);
    }
}