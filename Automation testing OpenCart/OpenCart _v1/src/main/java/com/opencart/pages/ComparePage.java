package com.opencart.pages;

import com.opencart.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class ComparePage extends BasePage {
    private final By productNames =
            By.xpath("//table//tr[td[1][normalize-space()='Product']]/td/a/strong");

    private final By removeButtons =
            By.cssSelector("table a.btn-danger[href*='remove=']");

    public ComparePage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        return driver.getCurrentUrl().contains("route=product/compare");
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement e : getElements(productNames)) {
            names.add(e.getText().trim());
        }
        return names;
    }

    public void removeFirstProduct() {
        WebElement first = getElements(removeButtons).get(0);
        click(removeButtons);
        wait.until(ExpectedConditions.stalenessOf(first));
    }
    private By addToCartButton(int index) {
        return By.xpath("(//table//form//button[contains(normalize-space(),'Add to Cart')])["
                + (index + 1) + "]");
    }

    private By cartSuccessAlert(String productName) {
        return By.xpath("//div[@id='alert']//div[contains(@class,'alert-success')][.//a[normalize-space()='"
                + productName + "']]");
    }
    public int getProductCount() {
        return driver.findElements(productNames).size();
    }

    public String addToCart(String productName) {
        int index = getProductNames().indexOf(productName);
        if (index < 0) {
            throw new IllegalArgumentException(productName + " is not on the compare page");
        }
        click(addToCartButton(index));
        return getText(cartSuccessAlert(productName));
    }

    public void removeAllProducts() {
        while (getProductCount() > 0) {
            removeFirstProduct();
        }
    }
    public void removeProduct(String productName) {
        int index = getProductNames().indexOf(productName);
        if (index < 0) {
            throw new IllegalArgumentException(productName + " is not on the compare page");
        }
        By removeBtn = By.xpath("(//table//a[contains(@class,'btn-danger')][contains(@href,'remove=')])["
                + (index + 1) + "]");
        WebElement btn = waitVisible(removeBtn);
        click(removeBtn);
        wait.until(ExpectedConditions.stalenessOf(btn));
    }
}