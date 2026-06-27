package mavenP;

// I have implemented Data Driven Testing using TestNG DataProvider.Test data is stored in Excel and fetched using Apache POI.
//The test method is parameterized to run multiple times with different datasets.Assertions are used to validate login success or failure.

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExcelLoginTest {

    // 👉 DataProvider is used for Data Driven Testing
    // 👉 It fetches data from Excel using ExcelRead class
    @DataProvider(name="loginData")
    public Object[][] getLoginData() throws Exception {
        return ExcelRead.getData();   // Excel se data aa raha hai
    }

    // 👉 Test method will run multiple times with different data sets
    @Test(dataProvider="loginData")
    public void loginTest(String username, String password) throws InterruptedException {

        // 👉 Launch browser
        WebDriver driver = new ChromeDriver();

        // 👉 Open application
        driver.get("https://www.saucedemo.com/");

        // 👉 Enter username and password (coming from Excel)
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);

        // 👉 Click login button
        driver.findElement(By.id("login-button")).click();

        Thread.sleep(2000);

        // 👉 Assertion: Validate login success
        // 👉 If URL contains 'inventory' → login successful
        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("inventory"),
                "Login Failed for: " + username);

        // 👉 Close browser
        driver.quit();
    }
}