/*package com.opencart.pages;
import com.opencart.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
public class CartPage extends BasePage {

    private final By cartRows     = By.cssSelector("#shopping-cart tbody tr");
    private final By removeButton = By.cssSelector("button[formaction*='cart.remove'], button[onclick*='cart.remove']");
    private final By content      = By.id("content");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage open(String baseUrl) {
        driver.get(baseUrl + "index.php?route=checkout/cart");
        return this;
    }

    public int getItemsCount() {
        List<WebElement> rows = driver.findElements(cartRows);
        return rows.size();
    }

    public void removeFirstItem() {
        click(removeButton);
    }

    public boolean isCartEmpty() {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(
                content, "Your shopping cart is empty"));
    }
}*/
package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CartPage extends BasePage {

    private final By cartRows     = By.cssSelector("#output-cart tbody tr");
    private final By removeButton = By.cssSelector("#shopping-cart a.btn-danger");
    private final By cartContent  = By.id("shopping-cart");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage open(String baseUrl) {
        driver.get(baseUrl + "index.php?route=checkout/cart");
        return this;
    }

    public int getItemsCount() {
        waitVisible(cartContent);
        List<WebElement> rows = driver.findElements(cartRows);
        return rows.size();
    }

    public void removeFirstItem() {
        click(removeButton);
    }

    public boolean isCartEmpty() {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(
                cartContent, "Your shopping cart is empty"));
    }
}