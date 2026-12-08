package testing;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

    private static ExtentReports extent;
    private static ExtentTest currentTest;

    // بيتعمل مرة واحدة بس لكل التشغيل
    private static synchronized ExtentReports getExtent() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
            spark.config().setReportName("OpenCart Automation Report");
            spark.config().setDocumentTitle("OpenCart Test Results");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Application", "OpenCart 4");
            extent.setSystemInfo("Tester", "اكتبي اسمك هنا");
        }
        return extent;
    }

    @Override
    public void onTestStart(ITestResult result) {
        // اسم التيست في التقرير: اسم الـ <test> في الـ xml + اسم الميثود
        String name = result.getTestContext().getName() + " | " + result.getMethod().getMethodName();
        currentTest = getExtent().createTest(name);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        currentTest.pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        currentTest.fail(result.getThrowable());

        WebDriver driver = getDriver(result);
        if (driver != null) {
            try {
                String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                currentTest.addScreenCaptureFromBase64String(base64, "Screenshot at failure");
                saveScreenshotFile(driver, result.getMethod().getMethodName());
            } catch (Exception e) {
                currentTest.warning("Could not take screenshot: " + e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (currentTest == null) {
            currentTest = getExtent().createTest(result.getMethod().getMethodName());
        }
        currentTest.skip(result.getThrowable() != null ? result.getThrowable().toString() : "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        getExtent().flush();   // بيكتب ملف التقرير
    }

    // بيجيب الـ driver من كلاس التيست نفسه (BaseTest)
    private WebDriver getDriver(ITestResult result) {
        Object instance = result.getInstance();
        if (instance instanceof BaseTest) {
            return ((BaseTest) instance).driver;
        }
        return null;
    }

    // بيحفظ نسخة صورة كملف PNG في فولدر screenshots
    private void saveScreenshotFile(WebDriver driver, String methodName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        Path dir = Paths.get("screenshots");
        Files.createDirectories(dir);
        Files.copy(src.toPath(), dir.resolve(methodName + "_" + time + ".png"));
    }
}