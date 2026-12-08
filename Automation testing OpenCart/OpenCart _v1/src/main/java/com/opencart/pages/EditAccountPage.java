package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;
public class EditAccountPage extends BasePage {
    private final By heading      = By.cssSelector("#content h1");
    private final By firstName    = By.id("input-firstname");
    private final By continueBtn  = By.cssSelector("#form-customer button[type='submit']");
    private final By successAlert = By.cssSelector("#alert .alert-success");
    public EditAccountPage(WebDriver driver) {
        super(driver);
    }
    public String getHeading() {
        return getText(heading);
    }
    public void changeFirstName(String newName) {
        type(firstName, newName);
        click(continueBtn);
    }
    public String getSuccessMessage() {
        return getText(successAlert);
    }
}