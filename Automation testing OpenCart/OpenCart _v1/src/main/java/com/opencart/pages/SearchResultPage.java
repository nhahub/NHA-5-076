package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
public class SearchResultPage extends BasePage {
    private final By heading      = By.cssSelector("#content h1");
    private final By products     = By.cssSelector("#product-list .product-thumb, #content .product-thumb");
    private final By productNames = By.cssSelector(".product-thumb h4 a");
    public SearchResultPage(WebDriver driver) {
        super(driver);
    }
    public int getResultsCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
        List<WebElement> list = driver.findElements(products);
        return list.size();
    }
    public String getFirstProductName() {
        return waitVisible(productNames).getText();
    }
    public ProductPage openFirstProduct() {
        click(productNames);
        return new ProductPage(driver);
    }
}