package RestAssuredPracticeAPIChaining;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.opentelemetry.context.Context;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;



public class CreateUser {
	
	@Test
	public static void create_user(ITestContext context){
		
		
		RestAssured.baseURI="https://reqres.in/api/users";
		
		Faker faker=new Faker();
		JSONObject req=new JSONObject();
		req.put("name",faker.name().fullName());
		req.put("gender", "Male");
		req.put("email", faker.internet().emailAddress());
		req.put("status", "Inactive");
		

		
		int id=given()
		.contentType(ContentType.JSON)
		.header("x-api-key","reqres-free-v1")
		.body(req.toString())
		
		.when()
		.post("")
		.jsonPath().getInt("id");
		
		System.out.println("Generated ID is "+id);
		
		//context.setAttribute("user_id", id);
		context.getSuite().setAttribute("user_id", id);
		
		

	}

}
