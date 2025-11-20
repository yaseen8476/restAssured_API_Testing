package RestAssuredPracticeAPIChaining;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class deleteUser {

	@Test
	public static void delete_user(ITestContext context) {
		
		
		//int id = (int) context.getAttribute("user_id");
		int id = (int) context.getSuite().getAttribute("user_id");
		
		RestAssured.baseURI="https://reqres.in/api/users";
		
		
		given()
		.contentType(ContentType.JSON)
		.header("x-api-key","reqres-free-v1")
		.pathParam("id", id)
		
		.when()
		.delete("/{id}")
		
		.then()
		.statusCode(204)
		.log().all();		
		
	}
}
