package tests;

import org.testng.annotations.Test;
import base.BaseClass_Hardcoded;
import pages.LoginPage_Hardcoded;
import utils.ConfigReader;

public class TestLogin_Hardcoded extends BaseClass_Hardcoded {

    @Test
    
    public void TestLogins() {
    	
        ConfigReader config = new ConfigReader();

        LoginPage_Hardcoded lp = new LoginPage_Hardcoded(driver);

        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();
    }
}
//WebDriver driver;