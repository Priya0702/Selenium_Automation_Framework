package restAssuredTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class Demo4_DELETE_Request {
	
	@Test

	public void deleteEmployeeRecord() {

		
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
		
	 

		given()
		.when()
		    .delete("/posts/3")
		.then()
		    .statusCode(200);
	 
		
}

}