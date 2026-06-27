package restAssuredTest;

import org.testng.annotations.Test;

//import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class Demo5_BasicValidation_json {
	
	@Test(priority=1)
	public void testStatusCode() {
		
		given()
		.when()
		.get("https://jsonplaceholder.typicode.com/posts/1")
		.then()
		.statusCode(200)
		.log().all();
	
		
		
		
		
		

}
}