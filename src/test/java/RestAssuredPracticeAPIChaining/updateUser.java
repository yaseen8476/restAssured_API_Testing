package RestAssuredPracticeAPIChaining;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;



public class updateUser {

	@Test
	public static void update_user(ITestContext context) {
		
		//int id = (int) context.getAttribute("user_id");
		int id = (int) context.getSuite().getAttribute("user_id");
		
		RestAssured.baseURI="https://reqres.in/api/users";
		
		Faker faker=new Faker();
		JSONObject req=new JSONObject();
		req.put("name",faker.name().fullName());
		req.put("gender", "Male");
		req.put("email", faker.internet().emailAddress());
		req.put("status", "Inactive");
		
		
		
		given()
		.contentType(ContentType.JSON)
		.header("x-api-key","reqres-free-v1")
		.body(req.toString())
		.pathParam("id", id)
		
		.when()
		.put("/{id}")

		.then()
		.statusCode(200)
		.log().all();
		
		
	}
}
