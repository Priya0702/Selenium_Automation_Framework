package utils.Screenshot;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

    // 👉 Screenshot capture method
    public static String captureScreenshot(WebDriver driver, String testName) {

        // Dynamic path (project ke andar save hoga)
        String path = System.getProperty("user.dir") + "/screenshots/" + testName + ".png";

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            File dest = new File(path);
            FileUtils.copyFile(src, dest);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return path; // 👉 Extent ke liye important
    }
}