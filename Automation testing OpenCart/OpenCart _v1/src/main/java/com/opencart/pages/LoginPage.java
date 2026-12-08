package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    private final By email    = By.id("input-email");
    private final By password = By.id("input-password");
    private final By loginBtn = By.cssSelector("#form-login button[type='submit']");
    private final By error    = By.cssSelector("#alert .alert-danger");
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public void login(String mail, String pass) {
        type(email, mail);
        type(password, pass);
        click(loginBtn);
    }

    public boolean isLoggedIn() {
        try {
            return wait.until(ExpectedConditions.urlContains("account/account"));
        } catch (TimeoutException e) {
            return false;
        }
    }
    public String getErrorMessage() {
        return getText(error);
    }
    private final By forgottenPasswordLink =
            By.cssSelector("#form-login a[href*='route=account/forgotten']");
    public ForgottenPasswordPage goToForgottenPassword() {
        click(forgottenPasswordLink);
        return new ForgottenPasswordPage(driver);
    }

}