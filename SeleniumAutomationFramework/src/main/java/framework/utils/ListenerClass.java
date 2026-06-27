package framework.utils;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import com.aventstack.extentreports.*;

import framework.base.Base;
import utils.Screenshot.ScreenshotUtil;

public class ListenerClass implements ITestListener {

    ExtentReports extent = ExtentManager.getReportInstance();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getName());

        // 👉 VERY IMPORTANT
        ExtentManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");

        try {
            Base base = (Base) result.getInstance();

            String path = ScreenshotUtil.captureScreenshot(
                    base.driver, result.getName() + "_PASS");

            test.addScreenCaptureFromPath(path);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        try {
            Base base = (Base) result.getInstance();

            String path = ScreenshotUtil.captureScreenshot(
                    base.driver, result.getName() + "_FAIL");

            test.addScreenCaptureFromPath(path);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush(); // 👉 report generate
    }
}