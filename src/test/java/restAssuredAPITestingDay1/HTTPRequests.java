package restAssuredAPITestingDay1;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.HashMap;
import org.testng.annotations.Test;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class HTTPRequests {
	
	int id;
	
	
/*
	@Test(priority=1)
	void demo()
	{
		
		System.out.println("TestNG Installed Properly");
		
		
	}
	
	*/
	
	
	@Test(priority=1)
	void getUsers()
	
	{
	given()
	
	.when()
		.get("https://reqres.in/api/users?page=2")
	   
	.then()
		.statusCode(200)
		//.body("page",equalTo(2))
		.log().all();
	
	}
	
	
	@Test(priority=2)
	 void createUser()
	 {
		 
		HashMap<String, String> data=new HashMap<String, String>();
		 data.put("name","shaik");
		 data.put("job","tester");
		 
		id=given()
		 	.contentType("application/json")
			 .body(data)
			 .header("x-api-key", "reqres-free-v1")
		 .when()
		 		.post("https://reqres.in/api/users")
		 		.jsonPath().getInt("id");
		 
		//then()
		//.statusCode(201)
		 //log().all();
		 
	 }
	
	@Test(priority=3,dependsOnMethods= {"createUser"})
	
	void updateUser()
	
	
	{
		
		HashMap<String, String> data=new HashMap<String, String>();
		 data.put("name","yaseen");
		 data.put("job","Automation Test Engineer");
		 
		given()
		 	.contentType("application/json")
			 .body(data)
			 .header("x-api-key", "reqres-free-v1")
		 
		 .when()
		 
		 	.put("https://reqres.in/api/users/"+id)
		 	
		 
		.then()
			.statusCode(200)
			.body("name",equalTo("yaseen"))
			.body("job",equalTo("Automation Test Engineer"))
			.log().all();
		
		
	}
	
	@Test(priority=4)
		void deleteUser()
		{
		
		given()
		.header("x-api-key", "reqres-free-v1")
		
		.when()
		
		.delete("https://reqres.in/api/users/"+id)
		
		.then()
		.statusCode(204)
		.log().all();
		
		
		
		
		}
	
	@Test(priority=5)
	void getUser()
	
	{
		
		given()
		
		.header("x-api-key", "reqres-free-v1")
		
		.when()
			.get("https://reqres.in/api/users/2")
		
		
		.then()
			.statusCode(200)
			.log().all();
		
		
		
		
	}
/*


	@Test(priority=1)	
	void createUser1()
	{
		HashMap<String, String> data=new HashMap<String, String>();
		 data.put("name","yaseen");
		 data.put("job","automation tester");
		
		
		id=given()
		.contentType("application/json")
		 .body(data)
		
		.when()
		.post("https://reqres.in/api/users")
		
		.jsonPath().getInt("id");
		
		//.then()
		//.statusCode(201)
		//.log().all();
		
		
		
	}
	
	
	@Test(priority=2,dependsOnMethods= {"createUser"})	
	void updateUser1()
	{
		HashMap<String, String> data=new HashMap<String, String>();
		 data.put("name","Shaik Yaseen");   
		 data.put("job","Senior automation test engineer");
		
		
		given()
		.contentType("application/json")
		 .body(data)
		
		.when()

	 	.put("https://reqres.in/api/users/"+id)
	 	
		
		
		.then()
		.statusCode(200)
		.body("name",equalTo("Shaik Yaseen"))
		.body("job",equalTo("Senior automation test engineer"))
		.log().all();
	
		
	}
	
	
	
	@Test(priority=7)
	void getUser1()
	
	{
		
		given()
		
		
		
		.when()
			.get("https://reqres.in/api/users/2")
		
		
		.then()
			.statusCode(200)
			.log().all();
		
		
	}
	*/
}
	
	
	
