package framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

// Page Object Model (POM) class
// Is class me hum login page ke elements aur actions define karte hain

public class Login {

    WebDriver driver;

    // PageFactory locator (POM concept)
    // Username textbox identify kar rahe hain
    @FindBy(id="user-name")
    WebElement username;

    // Password textbox locate kar rahe hain
    @FindBy(id="password")
    WebElement password;

    // Login button locate kar rahe hain
    @FindBy(id="login-button")
    WebElement loginBtn;
    
   

    // Constructor
    public Login(WebDriver driver) {

        // Driver reference assign kiya
        this.driver = driver;

        // PageFactory use karke elements initialize kiye
        // Ye Page Object Model + PageFactory implementation hai
        PageFactory.initElements(driver, this);
    }

    // Action method (POM method)
    // Username enter karne ka method
    public void enterUsername(String user) {

        username.sendKeys(user);
    }

    // Password enter karne ka method
    public void enterPassword(String pass) {

        password.sendKeys(pass);
    }

    // Login button click karne ka method
    public void clickLogin() {

        loginBtn.click();
    }
}