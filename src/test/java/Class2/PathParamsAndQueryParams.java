package Class2;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;



public class PathParamsAndQueryParams {

	
	@Test
	void PathParamsAndQueryParams()
	
	
	{
		
		given()
		.pathParam("MyPath1", "api")
		.pathParam("MyPath2", "users")
		.queryParam("page", 2)
		
		
		.when()
		.get("https://reqres.in/{MyPath1}/{MyPath2}")
				
		.then()
		.statusCode(200)
		.header("Content-Type", "application/json; charset=utf-8")
		.log().all()
		
		;
		
		
		
	}
	
	
	
	
}
