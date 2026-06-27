//package mavenP;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.*;
//import java.time.Duration;
//
//public class LoginTestWithTestNg {
//
//	
//		 WebDriver driver;
//
//		    @BeforeMethod
//		    public void setup() {
//		        driver = new ChromeDriver();
//		        driver.manage().window().maximize();
//		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		        driver.get("https://www.saucedemo.com/");
//		        
//		    }
//
//		    @Test
//		    public void loginTest() {
//		        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//		        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		        driver.findElement(By.id("login-button")).click();
////		        try {
////		            Thread.sleep(3000); // 3 seconds tak browser open rhega
////		        } catch (InterruptedException e) {
////		            e.printStackTrace();
////		        }
//		    }
//
//		    @AfterMethod
//		    
//		    public void tearDown() {
//		        driver.quit();
//		    }
//		
//
//	}
//
//
