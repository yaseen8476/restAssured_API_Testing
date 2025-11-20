package RestAssuredPracticeAPIChaining2;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


//post https://petstore.swagger.io/v2/user
//get https://petstore.swagger.io/v2/user/{username}
//put https://petstore.swagger.io/v2/user/{username}
//delete https://petstore.swagger.io/v2/user/{username}

public class createUser {
	
	@Test
	public static void createUser()
	{
		
		RestAssured.baseURI="https://petstore.swagger.io/v2/user";
		
		
		//Req Body Generation
		
		
		Faker faker=new Faker();
		
		JSONObject req=new JSONObject();
		req.put("name", faker.name().fullName());
		req.put("firstname",faker.name().firstName());
		req.put("gender", "Male");
		req.put("status", "Active");
		req.put("id", faker.number().randomNumber());
		
		
		
		given()
		.contentType(ContentType.JSON)
		.body(req.toString())
		
		.when()
		.post("")
		
		.then()
		.log().all();
	//	.jsonPath().getInt("id");
	//	System.out.println("Generated ID is: "+id);
		
		
		
	}

}
