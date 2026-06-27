package framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Listeners;

import com.aventstack.extentreports.MediaEntityBuilder;

import framework.base.Base;
import framework.pages.Login;
import framework.utils.DataProviders;
import framework.utils.ListenerClass;
import framework.utils.ExtentManager;
import utils.Screenshot.ScreenshotUtil;

@Listeners(ListenerClass.class)
public class LoginTests extends Base {

    @Test(dataProvider = "loginData", dataProviderClass = DataProviders.class)
    public void loginTest(String username, String password) {

        Login lp = new Login(driver);

        // 👉 Step 1
        String path1 = ScreenshotUtil.captureScreenshot(driver, "step1_login_page");
        ExtentManager.getTest().info("Login Page",
                MediaEntityBuilder.createScreenCaptureFromPath(path1).build());

        // 👉 Step 2
        lp.enterUsername(username);
        String path2 = ScreenshotUtil.captureScreenshot(driver, "step2_username");
        ExtentManager.getTest().info("Username Entered",
                MediaEntityBuilder.createScreenCaptureFromPath(path2).build());

        // 👉 Step 3
        lp.enterPassword(password);
        String path3 = ScreenshotUtil.captureScreenshot(driver, "step3_password");
        ExtentManager.getTest().info("Password Entered",
                MediaEntityBuilder.createScreenCaptureFromPath(path3).build());

        // 👉 Step 4
        lp.clickLogin();
        String path4 = ScreenshotUtil.captureScreenshot(driver, "step4_after_login");
        ExtentManager.getTest().info("After Login",
                MediaEntityBuilder.createScreenCaptureFromPath(path4).build());

        // 👉 Assertion
        String currentUrl = driver.getCurrentUrl();

        Assert.assertEquals(currentUrl,
                "https://www.saucedemo.com/inventory.html");
    }
}