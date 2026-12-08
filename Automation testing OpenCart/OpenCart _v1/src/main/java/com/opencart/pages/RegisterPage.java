package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {

    private final By firstName = By.id("input-firstname");
    private final By lastName  = By.id("input-lastname");
    private final By email     = By.id("input-email");
    private final By password  = By.id("input-password");
    private final By agree     = By.name("agree");
    private final By submit    = By.cssSelector("#form-register button[type='submit']");
    private final By heading   = By.cssSelector("#content h1");
    private final By error     = By.cssSelector("#alert .alert-danger, .invalid-feedback.d-block");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void register(String fName, String lName, String mail, String pass, boolean acceptPolicy) {
        type(firstName, fName);
        type(lastName, lName);
        type(email, mail);
        type(password, pass);
        if (acceptPolicy) {
            WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(agree));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
        }
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(submit));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }
    public String getSuccessHeading() {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(heading, "Your Account Has Been Created"));
        return getText(heading);
    }
    public boolean isErrorDisplayed() {
        return isDisplayed(error);
    }
}