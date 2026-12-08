package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;

public class LogoutPage extends BasePage {

    private final By heading = By.cssSelector("#content h1");

    public LogoutPage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return getText(heading);
    }
}