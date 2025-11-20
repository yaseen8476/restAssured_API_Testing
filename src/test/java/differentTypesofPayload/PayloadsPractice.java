package differentTypesofPayload;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;

import com.github.javafaker.Faker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class PayloadsPractice {

	public static void byUsingOrgJSON() {
		
		
		RestAssured.baseURI="https://reqres.in/api/users";
		
		Faker faker=new Faker();
		JSONObject req = new JSONObject();
		
		req.put("name", faker.name().fullName());
		req.put("name", faker.name().firstName());
		req.put("name", faker.name().lastName());
		req.put("name", faker.name().username());
		req.put("name", faker.internet().password());
		req.put("name", faker.internet().emailAddress());
		req.put("status", "Active");
		req.put("phoneNo", faker.phoneNumber().phoneNumber());
		
		
		
		
		given()
		.contentType(ContentType.JSON)
		.header(null)
		
		
		
		.when()
		
		
		
		
		.then()
		
		;
		
		
		
	}
	
	
}
