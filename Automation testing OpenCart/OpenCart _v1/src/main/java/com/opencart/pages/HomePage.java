package com.opencart.pages;
import com.opencart.base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class HomePage extends BasePage {
private final By myAccountMenu = By.xpath("//i[contains(@class,'fa-user')]/parent::span");
    private final By loginLink     = By.cssSelector("a[href*='account/login']");
    private final By registerLink  = By.cssSelector("a[href*='account/register']");
    private final By searchBox     = By.name("search");
    private final By searchButton = By.cssSelector("form[action*='search'] button[type='submit']");
    private final By desktopsLink = By.cssSelector("#narbar-menu a[href*='path=20'], #menu a[href*='path=20']");

    public CategoryPage goToDesktops() {
        driver.get("http://localhost/opencart/index.php?route=product/category&language=en-gb&path=20");
        return new CategoryPage(driver);
    }
    private final By menuToggler  = By.cssSelector("#menu button.navbar-toggler");
    private final By desktopsMenu = By.cssSelector("#menu a.nav-link[href*='path=20']");
   private final By showAllDesktops = By.xpath("//a[@class='dropdown-item' and normalize-space()='Show All Desktops']");
    public CategoryPage openDesktopsFromMenu() {
        WebElement toggler = driver.findElement(menuToggler);
        if (toggler.isDisplayed()) {
            click(menuToggler);
        }
        click(desktopsMenu);
        click(showAllDesktops);
        return new CategoryPage(driver);
    }
    public HomePage(WebDriver driver) {
        super(driver);
    }
    public LoginPage goToLogin() {
        click(myAccountMenu);
        click(loginLink);
        return new LoginPage(driver);
    }
    public RegisterPage goToRegister() {
        click(myAccountMenu);
        click(registerLink);
        return new RegisterPage(driver);
    }
    public SearchResultPage search(String keyword) {
        type(searchBox, keyword);
        click(searchButton);
        return new SearchResultPage(driver);}
    private final By firstWishlistBtn = By.cssSelector(".product-thumb button[formaction*='wishlist']");
    private final By alertSuccess     = By.cssSelector("#alert .alert-success");
    public void addFirstProductToWishlist() {
        click(firstWishlistBtn);
    }
    public String getAlertMessage() {
        return getText(alertSuccess);
    }
    private final By anyAlert = By.cssSelector("#alert .alert");
    public String getAnyAlertMessage() {
        return getText(anyAlert);
    }
    private By compareButton(String productName) {
        return By.xpath("//div[contains(@class,'product-thumb')][.//a[normalize-space()='"
                + productName + "']]//button[contains(@formaction,'product/compare.add')]");
    }
    private By compareSuccessAlert(String productName) {
        return By.xpath("//div[@id='alert']//div[contains(@class,'alert-success')][.//a[normalize-space()='"
                + productName + "']]");
    }
    private final By compareLinkInAlert =
            By.xpath("//div[@id='alert']//a[contains(@href,'route=product/compare')]");
    public void addToCompare(String productName) {
        click(compareButton(productName));
        waitVisible(compareSuccessAlert(productName));
    }
    public String getCompareSuccessText(String productName) {
        return getText(compareSuccessAlert(productName));
    }
    public ComparePage goToCompareFromAlert() {
        click(compareLinkInAlert);
        return new ComparePage(driver);
    }
    private final By currencyToggle =
            By.cssSelector("#form-currency .dropdown-toggle");
    private final By currencySymbol =
            By.cssSelector("#form-currency .dropdown-toggle strong");
    private By currencyOption(String code) {
        return By.cssSelector("#form-currency .dropdown-item[data-code='" + code + "']");
    }
    private By productPrice(String productName) {
        return By.xpath("//div[contains(@class,'product-thumb')][.//a[normalize-space()='"
                + productName + "']]//span[@class='price-new']");
    }
    public void changeCurrency(String code, String expectedSymbol) {
        click(currencyToggle);
        click(currencyOption(code));
        wait.until(ExpectedConditions.textToBe(currencySymbol, expectedSymbol));
    }
    public String getCurrencySymbol() {
        return getText(currencySymbol).trim();
    }
    public String getProductPrice(String productName) {
        return getText(productPrice(productName)).trim();
    }
    }
