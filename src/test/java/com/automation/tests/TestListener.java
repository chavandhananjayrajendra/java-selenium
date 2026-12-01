package com.automation.tests;

import com.automation.utilities.ExtentReportManager;
import com.automation.utilities.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class TestListener implements ITestListener {

    ExtentReports extent =
            ExtentReportManager.getReportInstance();

    ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                extent.createTest(result.getName());

        test.set(extentTest);
    }
 public record Employee (String name,int age){}



    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.get().fail(result.getThrowable());

        // Get WebDriver from test class
        Object currentClass = result.getInstance();

        if (currentClass instanceof LoginTestwithReport) {

            LoginTestwithReport loginTest =
                    (LoginTestwithReport) currentClass;

            if (loginTest.driver != null) {

                String screenshotPath =
                        ScreenshotUtil.captureScreenshot(
                                loginTest.driver,
                                result.getName()
                        );

                test.get().fail(
                        "Failure Screenshot",
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(screenshotPath)
                                .build()
                );
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(
            org.testng.ITestContext context) {

        extent.flush();
    }
}

