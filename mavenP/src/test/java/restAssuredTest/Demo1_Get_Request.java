package restAssuredTest;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class Demo1_Get_Request {

	
	@Test
	public void getWeatherDetails() 
	{
		
		given()
		.when()
		     .get("https://jsonplaceholder.typicode.com/posts")
		.then()
		     .statusCode(200)
		     .statusLine("HTTP/1.1 200 OK")
		     .body("title[0]", equalTo("sunt aut facere repellat provident occaecati excepturi optio reprehenderit"));
	
	}}
