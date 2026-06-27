package mavenP;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;  // TestNG assertion import

public class Assertion {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        // Title get kar rahe hain
        String title = driver.getTitle();

        // Console me print
        System.out.println(title);

        // Assertion laga rahe hain
        Assert.assertEquals(title, "Google");

        driver.quit();
    }
}