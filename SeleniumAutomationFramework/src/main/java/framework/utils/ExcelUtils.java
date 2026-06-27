package framework.utils;

public class ExcelUtils {

    // 👉 MUST: same method name + return type
    public static Object[][] getData() throws Exception {

        // 👉 Temporary data (testing ke liye)
        Object[][] data = {
                {"standard_user", "secret_sauce"},
                {"user1", "user123"}
        };

        return data;
    }
}