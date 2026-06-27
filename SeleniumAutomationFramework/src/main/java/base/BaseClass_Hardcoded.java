package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import utils.ConfigReader;

import java.time.Duration;

public class BaseClass_Hardcoded {

    public WebDriver driver;
    ConfigReader config;

    @BeforeMethod
    public void setup() {
    	  config = new ConfigReader();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
