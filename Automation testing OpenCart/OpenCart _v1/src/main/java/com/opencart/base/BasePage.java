package com.opencart.base;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
protected void click(By locator) {
    for (int attempt = 0; attempt < 3; attempt++) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            scrollToElement(element);
            try {
                element.click();
            } catch (ElementClickInterceptedException e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            }
            return;
        } catch (StaleElementReferenceException | JavascriptException e) {
            if (attempt == 2) throw e;
        } catch (WebDriverException e) {
            if (attempt == 2 || !e.getMessage().contains("does not belong to the document")) throw e;
        }
    }
}
protected void type(By locator, String text) {
    WebElement element = waitVisible(locator);
    scrollToElement(element);
    element.clear();
    element.sendKeys(text);
}
    protected String getText(By locator) {
        return waitVisible(locator).getText();
    }
    protected boolean isDisplayed(By locator) {
        try {
            return waitVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
    protected List<WebElement> getElements(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElements(locator);
    }
    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
    }
}