package framework.utils;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name="loginData")
    public static Object[][] getLoginData() throws Exception {

        return ExcelUtils.getData();   
    }
}