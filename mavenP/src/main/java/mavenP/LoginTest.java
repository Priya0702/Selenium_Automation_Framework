//package mavenP;
//
//
//		import org.openqa.selenium.By;
//		import org.openqa.selenium.WebDriver;
//		import org.openqa.selenium.chrome.ChromeDriver;
//
//		public class LoginTest {
//
//		    public static void main(String[] args) {
//
//		        WebDriver driver = new ChromeDriver();
//
//		        // Open website
//		        driver.get("https://www.saucedemo.com/");
//
//		        // Maximize window
//		        driver.manage().window().maximize();
//
//		        // Enter username
//		        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//
//		        // Enter password
//		        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//
//		        // Click login button
//		        driver.findElement(By.id("login-button")).click();
//
//		        // Print title (just for confirmation)
//		        System.out.println("Title: " + driver.getTitle());
//		        try {
//		            Thread.sleep(3000); // 3 seconds tak browser open rhega
//		        } catch (InterruptedException e) {
//		            e.printStackTrace();
//		        }
//
//		        // Close browser
//		        driver.quit();
//		    }
//		
//
//	}
//
//
