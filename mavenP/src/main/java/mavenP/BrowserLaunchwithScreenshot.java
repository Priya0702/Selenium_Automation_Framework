//package mavenP;
//import java.io.File;
//import java.io.IOException;
//
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.apache.commons.io.FileUtils;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import utils.ScreenshotUtil.*;
//
//public class BrowserLaunchwithScreenshot {
//
//	public static void main(String[] args) throws IOException {
//	WebDriver driver = new ChromeDriver();
//	driver.get(("https://www.google.com"));
//	System.out.print(driver.getTitle());
//	// ScreenshotUtil.captureScreenshot(driver, "GooglePage");
//    // Screenshot code
//  TakesScreenshot ts = (TakesScreenshot) driver;
//   File src = ts.getScreenshotAs(OutputType.FILE);
//    FileUtils.copyFile(src, new File("C:\\Users\\Public\\GooglePage.png"));
//	
//	driver.quit();
//
//	}
//
//}
