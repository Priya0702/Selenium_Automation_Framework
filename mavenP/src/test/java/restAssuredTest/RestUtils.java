package restAssuredTest;

import org.apache.commons.lang3.RandomStringUtils;

public class RestUtils {

    // Static first name return karega
    public static String getFirstName() {
        return "smith";
    }

    // Last name ke liye 1 random alphabet generate karega
    public static String getLastName() {
        String generatedString = RandomStringUtils.secure().nextAlphabetic(1);
        return "khan" + generatedString;
    }

    // Username ke liye random alphabet add karega
    public static String getUserName() {
        String generatedString = RandomStringUtils.secure().nextAlphabetic(1);
        return "Johntest" + generatedString;
    }

    // Password ke liye random alphabet add karega
    public static String getPassword() {
        String generatedString = RandomStringUtils.secure().nextAlphabetic(1);
        return "Johnpass" + generatedString;
    }

    // Random email generate karega
    public static String getEmail() {
        String generatedString = RandomStringUtils.secure().nextAlphabetic(1);
        return generatedString + "@gmail.com";
    }
}