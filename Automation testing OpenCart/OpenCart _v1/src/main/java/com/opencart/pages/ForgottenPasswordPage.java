package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgottenPasswordPage extends BasePage {

    private final By emailInput = By.id("input-email");
    private final By continueButton = By.cssSelector("#form-forgotten button[type='submit']");
    private final By successAlert = By.cssSelector(".alert-success");
    private final By dangerAlert = By.cssSelector("#alert .alert-danger");
    private final By emailError = By.id("error-email");

    public ForgottenPasswordPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        return driver.getCurrentUrl().contains("route=account/forgotten");
    }

    public void submitEmail(String email) {
        type(emailInput, email);
        click(continueButton);
    }
    public String getSuccessMessage() {
        wait.until(d -> d.getCurrentUrl().contains("route=account/login"));
        return getText(successAlert);
    }
    public String getDangerMessage() {
        return getText(dangerAlert);
    }
    public String getEmailFieldError() {
        wait.until(d -> !d.findElement(emailError).getAttribute("textContent").trim().isEmpty());
        return driver.findElement(emailError).getAttribute("textContent").trim();
    }
}