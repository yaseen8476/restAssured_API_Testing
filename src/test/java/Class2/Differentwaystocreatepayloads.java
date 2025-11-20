package Class2;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


/*

Different ways to create post request body
1) Post request body using HashMap
2) Post request body using Org.JSON
3) Post request body using POJO
4) Post request body using External JSON File

*/



public class Differentwaystocreatepayloads {

	
	int id;
	//1) Post request body using HashMap
	
//	@Test(priority=1)
	void testPostUsingHashMap()
	
	{
		
		HashMap <String, String> data = new HashMap <String, String>();
		data.put("name", "Shaik Yaseen");
		data.put("job", "Automation Test Engineer");
		data.put("location", "Bangalore");

		
		
		given()
		.contentType("application/json")
		.body(data)
		.header("x-api-key", "reqres-free-v1")
		
		.when()

		.post("https://reqres.in/api/users")
		
		.then()
		.statusCode(201)
		.body("name",equalTo( "Shaik Yaseen"))
		.body("job",equalTo("Automation Test Engineer"))
		.body("location",equalTo("Bangalore"))
		.header("Content-Type","application/json; charset=utf-8")
		.log().all();
		
		
	}

	
	//2) Post request body using Org.JSON
	
	//@Test(priority=2)
	void testPostUsingOrgJSON()
	
	{
		
		JSONObject data=new JSONObject();
		data.put("name", "Shaik Yaseen");
		data.put("job", "Automation Test Engineer");
		data.put("location", "Bangalore");
		data.put("Phone", "9999999999");
		String coursesArr[] = {"C","C++"};
		data.put("courses", coursesArr);
		
		id=given()
		.contentType("application/json")
		.body(data.toString())
		.header("x-api-key", "reqres-free-v1")
		
		.when()
		.post("https://reqres.in/api/users")
		.jsonPath().getInt("id");
		
	/*	.then()
		.statusCode(201)
		.body("name",equalTo( "Shaik Yaseen"))
		.body("job",equalTo("Automation Test Engineer"))
		.body("location",equalTo("Bangalore"))
		.header("Content-Type","application/json; charset=utf-8")
		.log().all();
		*/
		
	}
	
	//@Test(priority=3,dependsOnMethods={"testPostUsingOrgJSON"})
	void deleteuser()
	
	{
		given()
		.header("x-api-key", "reqres-free-v1")
		
		
		.when()
		.delete("https://reqres.in/api/users/"+id)
		
		.then()
		.statusCode(204)
		.log().all();
		
	}
	
	//3) Post request body using POJO

	//@Test(priority=4)
	void testPostUsingPOJO()
	{
		
		POJO_PostRequest data=new POJO_PostRequest();
		data.setName("Shaik Yaseen");
		data.setJob("Automation Test Engineer");
		data.setLocation("Bangalore");
		data.setPhone("9999999999");
		String coursesArr[] = {"C","C++"};
		data.setCourses(coursesArr);
		
		
		 given()
		.contentType("application/json")
		.body(data)
		.header("x-api-key", "reqres-free-v1")
		
		.when()
		.post("https://reqres.in/api/users")

		
		.then()
		.statusCode(201)
		.body("name",equalTo( "Shaik Yaseen"))
		.body("job",equalTo("Automation Test Engineer"))
		.body("location",equalTo("Bangalore"))
		.header("Content-Type","application/json; charset=utf-8")
		.log().all();
	
		
	}
	
	//4) Post request body using External JSON File
	//@Test(priority=5)
	void testPostUsingExternalJsonFile() throws FileNotFoundException
	{
		
		File f=new File(".\\body.json");
		
		FileReader fr=new FileReader(f);
		JSONTokener jt=new JSONTokener(fr);
		JSONObject data=new JSONObject(jt);
		
		
		 given()
		.contentType("application/json")
		.body(data.toString())
		.header("x-api-key", "reqres-free-v1")
		
		.when()
		.post("https://reqres.in/api/users") 

		
		.then()
		.statusCode(201)
		.body("name",equalTo( "Shaik Yaseen"))
		.body("job",equalTo("Automation Test Engineer"))
		.body("location",equalTo("Bangalore"))
		.header("Content-Type","application/json; charset=utf-8")
		.log().all();
	
		
	}
	
	@Test
	void externaljsonfile() throws FileNotFoundException
	{
		
		File f=new File(".\\body.json");
		FileReader fr=new FileReader(f);
		JSONTokener ft=new JSONTokener(fr);
		JSONObject yash=new JSONObject(ft);
			
		
		given()
		.contentType("application/json")
		.body(yash.toString())
		.header("x-api-key","reqres-free-v1")
		.pathParam("PathParam1", "users")
		
		.when()
		.post("https://reqres.in/api/{PathParam1}")
		.then()
		.statusCode(201)
		.header("Content-Type","application/json; charset=utf-8")
		.body("name", equalTo("Shaik Yaseen"))
		.body("job", equalTo("Automation Test Engineer"))
		.body("location", equalTo("Chennai"))
		.body("phone", equalTo("9999999999"))
		.body("courses[0]", equalTo("Java"))
		.body("courses[1]", equalTo("RestAssured"))
		.log().all()
			
		
		;
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
}
