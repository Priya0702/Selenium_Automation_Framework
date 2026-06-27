package restAssuredTest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Demo3_PUT_Request {



	// HashMap body data store karega
    public static HashMap<String, Object> map = new HashMap<String, Object>();

    // Random data utility class se values le rahe hain
    String FName = RestUtils.getFirstName();
    String LName = RestUtils.getLastName();
    //String userId = RestUtils.getUserName();

    @BeforeClass
    public void putData() {

        // JSONPlaceholder API ke expected fields
        map.put("title", FName);     // title field
        map.put("body", LName);      // body field
        //map.put("userId", Johntest);        // user id

        // Base URI set kar rahe hain
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void testPUT() {

        given()
            .contentType("application/json")   // request content type
            .body(map)                         // request body

        .when()
            .put("/posts/3")                   // PUT request endpoint

        .then()
            .statusCode(200)                   // expected status code
            .body("title", equalTo(FName))     // response validation
            .log().all();                      // complete response print
    }
}