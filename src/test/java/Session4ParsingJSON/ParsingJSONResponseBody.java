package Session4ParsingJSON;

import static org.testng.Assert.assertEquals;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;



public class ParsingJSONResponseBody {

	//@Test(priority=1)
	public static void ParsingJSONResponseData() {
		
		//Approach1
		
		RestAssured.baseURI = "https://reqres.in/api/users";
		
/*
		given()
		.contentType("application/json")
		.header("x-api-key","reqres-free-v1")
		.queryParam("page", 2)

		.when()
		.get("")

		.then()
		.statusCode(200)
		.header("Content-Type", "application/json; charset=utf-8")
		.body("data[3].avatar", equalTo("https://reqres.in/img/faces/10-image.jpg")) 
		;
		
		*/

		Response res=given()
		.contentType("application/json")
		.header("x-api-key","reqres-free-v1")
		.queryParam("page", 2)

		.when()
		.get("");
		Assert.assertEquals(res.getStatusCode(),200); //validation 1
		Assert.assertEquals(res.getContentType(), "application/json; charset=utf-8");
		String imagevalue=res.jsonPath().get("data[3].avatar").toString();
		Assert.assertEquals(imagevalue, "https://reqres.in/img/faces/10-image.jpg");
	}
	
	@Test(priority=2)
	public static void TestParsingJSONResponseData() {
		
		//Approach1
		
		RestAssured.baseURI = "https://reqres.in/api/users";
		
/*
		given()
		.contentType("application/json")
		.header("x-api-key","reqres-free-v1")
		.queryParam("page", 2)

		.when()
		.get("")

		.then()
		.statusCode(200)
		.header("Content-Type", "application/json; charset=utf-8")
		.body("data[3].avatar", equalTo("https://reqres.in/img/faces/10-image.jpg")) 
		;
		
		*/

		Response res=given()
		.contentType(ContentType.JSON)
		.header("x-api-key","reqres-free-v1")
		.queryParam("page", 2)

		.when()
		.get("");

	/*	Assert.assertEquals(res.getStatusCode(),200); //validation 1
		Assert.assertEquals(res.getContentType(), "application/json; charset=utf-8");
		String imagevalue=res.jsonPath().get("data[3].avatar").toString();
		Assert.assertEquals(imagevalue, "https://reqres.in/img/faces/10-image.jpg");
	*/
		//JSONObject class
		
		JSONObject jo=new JSONObject(res.asString()); // converting response to json object type
		//JSONArray jr=new JSONArray(res.toString());
;		
		boolean Status= false;
		for(int i=0; i<jo.getJSONArray("data").length();i++)
		{
			
			String dataTitle=jo.getJSONArray("data").getJSONObject(i).get("avatar").toString();
			System.out.println(dataTitle);
			
			if(dataTitle.equals("https://reqres.in/img/faces/11-image.jpg")) 
			{
				Status = true;
				break;
				
			}
		}
	}
	
}
