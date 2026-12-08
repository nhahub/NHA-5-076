package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WishlistPage extends BasePage {

    private final By heading      = By.cssSelector("#content h1");
    private final By rows         = By.cssSelector("#wishlist tbody tr");
    private final By removeButton = By.cssSelector("#wishlist a.btn-danger");
    private final By wishlistBox  = By.id("wishlist");

    public WishlistPage(WebDriver driver) {
        super(driver);
    }
public WishlistPage open() {
    String url = waitVisible(By.id("wishlist-total")).getAttribute("href");
    driver.get(url);
    waitVisible(heading);
    return this;
}
    public String getHeading() {
        return getText(heading);
    }
    public int getItemsCount() {
        waitVisible(heading);
        return driver.findElements(rows).size();
    }
    public void removeFirstItem() {
        click(removeButton);
    }
    public boolean isEmpty() {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(
                wishlistBox, "Your wish list is empty"));
    }
}