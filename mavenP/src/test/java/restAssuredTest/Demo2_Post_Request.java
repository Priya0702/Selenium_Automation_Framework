package restAssuredTest;

import java.util.HashMap;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Demo2_Post_Request {

    HashMap<String, String> map = new HashMap<>();

    @BeforeClass
    public void postData() {

        map.put("FirstName", RestUtils.getFirstName());
        map.put("LastName", RestUtils.getLastName());
        map.put("UserName", RestUtils.getUserName());
        map.put("Password", RestUtils.getPassword());
        map.put("Email", RestUtils.getEmail());

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }   // ✅ yaha method close

    @Test
    public void testPost() {

        given()
            .contentType("application/json")
            .body(map)

        .when()
            .post("/posts")

        .then()
            .statusCode(201)
            .body("FirstName", equalTo(map.get("FirstName")));
    }
}