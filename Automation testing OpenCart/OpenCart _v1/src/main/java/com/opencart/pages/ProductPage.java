package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;

public class ProductPage extends BasePage {
    private final By title        = By.cssSelector("#content h1");
    private final By addToCartBtn = By.id("button-cart");
    private final By successAlert = By.cssSelector("#alert .alert-success");
    private final By reviewTab = By.cssSelector("a[href='#tab-review']");
    private final By reviewAuthor = By.id("input-author");
    private final By reviewText = By.id("input-text");
    private final By reviewSubmit = By.id("button-review");
    private final By reviewSuccessAlert = By.cssSelector("#alert .alert-success");
    private final By authorError = By.id("error-author");
    private final By textError = By.id("error-text");
    private final By ratingError = By.id("error-rating");

    public ProductPage(WebDriver driver) {
        super(driver);
    }
    public String getProductTitle() {
        return getText(title);
    }
    public void addToCart() {
        click(addToCartBtn);
    }
    public String getSuccessMessage() {
        return getText(successAlert);
    }

    private By ratingOption(int rating) {
        return By.cssSelector("#input-rating input[value='" + rating + "']");
    }
    public void openReviewsTab() {
        click(reviewTab);
        waitVisible(reviewAuthor);
    }
    public void submitReview(String name, String text, int rating) {
        type(reviewAuthor, name);
        type(reviewText, text);
        if (rating > 0) {
            click(ratingOption(rating));
        }
        click(reviewSubmit);
    }
    public String getReviewSuccessMessage() {
        return getText(reviewSuccessAlert);
    }
    public String getAuthorError() { return waitForErrorText(authorError); }
    public String getTextError()   { return waitForErrorText(textError); }
    public String getRatingError() { return waitForErrorText(ratingError); }
    private String waitForErrorText(By locator) {
        wait.until(d -> !d.findElement(locator).getAttribute("textContent").trim().isEmpty());
        return driver.findElement(locator).getAttribute("textContent").trim();
    }
}
