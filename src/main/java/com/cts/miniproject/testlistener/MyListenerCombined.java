package com.cts.miniproject.testlistener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.cts.miniproject.seleniumutils.ScreenShotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.HashMap;
import java.util.Map;

public class MyListenerCombined implements ITestListener {

    // ExtentReports instance for generating the report
    private static ExtentReports extent;
    // Thread-safe ExtentTest instance for parallel test execution
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();
    // Map to store WebDriver instances per test class
    private static final Map<String, WebDriver> driverMap = new HashMap<>();

    // Static block to configure ExtentReports
    static {
        String reportPath = "test-output/MergedExtentReport/ExtentReport.html";
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setDocumentTitle("Automation Report"); // Set document title
        spark.config().setReportName("Find Interest"); // Set report name
        spark.config().setTheme(Theme.DARK); // Set theme to dark

        extent = new ExtentReports();
        extent.attachReporter(spark); // Attach reporter to ExtentReports
        extent.setSystemInfo("Tester", "Sumana"); // Add system info
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Browser", "Chrome");
    }

    // Called when a test starts
    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(
                result.getTestClass().getRealClass().getSimpleName() + " :: " + result.getMethod().getMethodName());
        test.log(Status.INFO, "Test Started: " + result.getMethod().getMethodName());
        testThread.set(test); // Store test instance in thread-local
    }

    // Called when a test passes
    @Override
    public void onTestSuccess(ITestResult result) {
        testThread.get().log(Status.PASS, "Test Passed");
    }

    // Called when a test fails
    @Override
    public void onTestFailure(ITestResult result) {
        Object testClassInstance = result.getInstance();
        WebDriver driver = getDriverFromTestClass(testClassInstance); // Get WebDriver from test class
        String screenshotPath = ScreenShotUtil.takeScreenShot(driver, result.getName()); // Take screenshot
        testThread.get().log(Status.FAIL, "Test Failed: " + result.getThrowable()); // Log failure
        testThread.get().addScreenCaptureFromPath(screenshotPath); // Attach screenshot to report
        System.out.println("Screenshot saved at: " + screenshotPath);
    }

    // Called when a test is skipped
    @Override
    public void onTestSkipped(ITestResult result) {
        testThread.get().log(Status.SKIP, "Test Skipped");
    }

    // Called when all tests in the context are finished
    @Override
    public void onFinish(ITestContext context) {
        extent.flush(); // Write all information to the report
    }

    // Utility method to extract WebDriver instance from the test class using reflection
    private WebDriver getDriverFromTestClass(Object testInstance) {
        try {
            return (WebDriver) testInstance.getClass().getField("driver").get(testInstance);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
