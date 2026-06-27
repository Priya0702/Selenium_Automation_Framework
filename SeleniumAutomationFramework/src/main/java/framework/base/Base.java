package framework.base;

// Selenium WebDriver main interface jo browser control karta hai
import org.openqa.selenium.WebDriver;

// Chrome browser launch karne ke liye class
import org.openqa.selenium.chrome.ChromeDriver;

// TestNG annotations (test ke pehle aur baad me run hone wale methods)
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

// Time related settings (wait apply karne ke liye)
import java.time.Duration;

// ConfigReader class jo config.properties file read karti hai
import utils.ConfigReader;
import utils.Screenshot.ScreenshotUtil; 
import org.testng.ITestResult; 

public class Base {

    // WebDriver object jo pura framework me browser control karega
    public WebDriver driver;

    // ConfigReader object jo config file se data read karega
    public ConfigReader config;

    // @BeforeMethod ka matlab hai ye method har test ke pehle run hoga
    @BeforeMethod
    public void setup() {

        // ConfigReader object create kiya taaki properties file read ho sake
        config = new ConfigReader();

        // Chrome browser launch kiya
        driver = new ChromeDriver();

        // Browser window maximize kar diya
        driver.manage().window().maximize();

        // Implicit wait apply kiya (agar element late load ho)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Website open kar rahe hain (URL config file se aa raha hai)
        driver.get(config.getUrl());
    }

    // @AfterMethod ka matlab hai ye method har test ke baad run hoga
    @AfterMethod
    public void tearDown(ITestResult result) {

        try {

            // Har test ke baad screenshot capture karega (PASS ya FAIL)
            ScreenshotUtil.captureScreenshot(driver, result.getName());

        } catch (Exception e) {

            e.printStackTrace();
        }


        // Browser close kar deta hai
        driver.quit();
    }
}