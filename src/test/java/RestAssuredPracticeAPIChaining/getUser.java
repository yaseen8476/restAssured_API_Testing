package RestAssuredPracticeAPIChaining;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;




public class getUser {
	
	@Test
	public static void get_user(ITestContext context) {
		
		RestAssured.baseURI="https://reqres.in/api/users";
		
		//int id = (int) context.getAttribute("user_id");
		
		given()
		.contentType(ContentType.JSON)
		.header("x-api-key","reqres-free-v1")
		//.pathParam("id", id)
		
		.when()
		.get("")

		.then()
		.statusCode(200)
		.log().all();
		
		
	}

}
