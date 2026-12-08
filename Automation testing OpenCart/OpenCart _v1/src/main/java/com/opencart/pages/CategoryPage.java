package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class CategoryPage extends BasePage {

    private final By heading      = By.cssSelector("#content h1");
    private final By sortSelect   = By.id("input-sort");
    private final By products     = By.cssSelector("#product-list .product-thumb");
    private final By productNames = By.cssSelector("#product-list .product-thumb h4 a");
    private final By prices       = By.cssSelector("#product-list .product-thumb .price-new, #product-list .product-thumb .price-regular");

    public CategoryPage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return getText(heading);
    }

    public int getProductsCount() {
        waitVisible(heading);
        return driver.findElements(products).size();
    }

   public void sortBy(String visibleText) {
       new Select(waitVisible(sortSelect)).selectByVisibleText(visibleText);
       wait.until(ExpectedConditions.urlContains("sort="));
       waitVisible(productNames);
   }
    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement e : driver.findElements(productNames)) {
            names.add(e.getText().trim());
        }
        return names;
    }

    public List<Double> getPrices() {
        List<Double> list = new ArrayList<>();
        for (WebElement e : driver.findElements(prices)) {
            list.add(Double.parseDouble(e.getText().replace("$", "").replace(",", "").trim()));
        }
        return list;
    }
}