package testing;
import com.opencart.pages.AccountPage;
import com.opencart.pages.HomePage;
import com.opencart.pages.LoginPage;
import com.opencart.pages.ProductPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL = "http://localhost/opencart/";

//    @BeforeMethod
//    public void setUp() {
//        driver = new EdgeDriver();
//        driver.manage().window().maximize();
//        driver.get(BASE_URL);
//    }
@Parameters("browser")
@BeforeMethod
public void setUp(@Optional("edge") String browser) {
    switch (browser.toLowerCase()) {
        case "chrome":
            driver = new ChromeDriver();
            break;
        case "firefox":
            driver = new FirefoxDriver();
            break;
        default:
            driver = new EdgeDriver();
    }
    System.out.println("Running on browser: " + browser);
    driver.manage().window().maximize();
    driver.get(BASE_URL);
}
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
protected void addIphoneToCart() {
    ProductPage product = new HomePage(driver).search("iPhone").openFirstProduct();
    product.addToCart();
    product.getSuccessMessage();
}
protected AccountPage loginAsValidUser() {
    LoginPage loginPage = new HomePage(driver).goToLogin();
    loginPage.login("tester123@gmail.com", "tester123member");
    Assert.assertTrue(loginPage.isLoggedIn(), "Login failed");
    return new AccountPage(driver);
}
}