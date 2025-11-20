package RestAssuredPractice;


import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.testng.annotations.Test;
import org.json.JSONObject;
import org.json.JSONTokener;

import Class2.POJO_PostRequest;
import Class2.PathParamsAndQueryParams;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;


//1) Post request by using HasMap
//2) Post Request by using Org.JSON
//3) Post request by using POJO(Plain Old Java Object)
//4) Post request by using External JSON file


	public class Yaseen_Test_Practice {
		
		int id;
		
		//public static String base_url = "https://reqres.in/api/users";
		//1) Post request by using HasMap
	//	@Test(priority=1)
		void PostRequestusingHashMap()
		{
			RestAssured.baseURI="https://reqres.in/api/users";
			

			HashMap req=new HashMap();
			req.put("name", "Shaik");
			req.put("job", "Automation Test Engineer");
			req.put("location", "Chennai,Tamilnadu");
			req.put("phone", "9999999999");
			String couresesArr[]= {"C","C++","Java","restAssured","Azure Devops"};
			req.put("courses", couresesArr);
			String detailsArr[]= {"Amount","Currency","Payment Mode"};
			req.put("details", detailsArr);
			
			given()
			.contentType("application/json")
			.header("x-api-key","reqres-free-v1")
			//.pathParam("MyPath", "api")
			//.pathParam("MyPath1", "users")
			.body(req)
						
			.when()
			.post("")
			
			.then()
			.statusCode(201)
			.log().all()
			;
			
			
		}
		
		//2) Post Request by using Org.JSON
	//	@Test(priority=2)
		void PostRequestusingOrgJson()
		{
			RestAssured.baseURI = "https://reqres.in/api/users";
			
			JSONObject req=new JSONObject();
			req.put("name", "Prem");
			req.put("job", "Senior Automation Test Engineer");
			req.put("location", "Chennai,Tamilnadu");
			req.put("phone", "9999999999");
			String couresesArr[]= {"C","C++","Java","restAssured","Azure Devops"};
			req.put("courses", couresesArr);
			String detailsArr[]= {"Amount","Currency","Payment Mode"};
			req.put("details", detailsArr);
			
			given()
			.header("Content-Type", "application/json")
			.header("x-api-key","reqres-free-v1")
			.body(req.toString())
			//.pathParam("MyPath", "api")
			//.pathParam("MyPath1", "users")
			
			.when()
			.post("")
			
			.then()
			.statusCode(anyOf(equalTo(200),equalTo(201)))
			.log().all()
			
			;

			
		}
		//3) Post request by using POJO(Plain Old Java Object)
	//	@Test(priority=3)
		void PostRequestusingPOJO()
		{
			RestAssured.baseURI = "https://reqres.in/api/users";
			
			POJO_PostRequest req=new POJO_PostRequest();
			req.setName("Madhan");
			req.setJob("Automation Test Lead");
			req.setLocation("Chennai,Tamilnadu");
			req.setPhone("9999999999");
			String couresesArr[]= {"C","C++","Java","restAssured","Azure Devops"};
			req.setCourses(couresesArr);
			String detailsArr[]= {"Amount","Currency","Payment Mode"};
			req.setDetails(detailsArr);
			
			
			given()
			.contentType("application/json")
			.header("x-api-key","reqres-free-v1")
			.body(req)
			//.pathParam("MyPath", "api")
			//.pathParam("MyPath1", "users")
			
			
			.when()
			.post("")
			
			.then()
			.statusCode(anyOf(equalTo(200),equalTo(201)))
			.log().all()
			
			;
			
			
		}
		
		//4) Post request by using External JSON file
	//	@Test(priority=4)
		void PostRequestusingExternalJSONFile() throws FileNotFoundException
		{
			
			RestAssured.baseURI = "https://reqres.in/api/users";
			
			
			File f=new File(".\\complexrequest.json");
			FileReader fr=new FileReader(f);
			JSONTokener jt=new JSONTokener(fr);
			JSONObject req=new JSONObject(jt);
			
			
			
			
			given()
			.contentType("application/json")
			.header("x-api-key","reqres-free-v1")
			.body(req.toString())
			//.pathParam("MyPath", "api")
			//.pathParam("MyPath1", "users")
			
			
			.when()
			.post("")
			
			.then()
			.statusCode(anyOf(equalTo(200),equalTo(201)))
			.log().all()
			;
			
		}

		
		//https://reqres.in/api/users?page=2
		
		//@Test(priority=5)
		void getuserdetailsList()
		{
			
			//RestAssured.baseURI = "https://reqres.in/api/users";
			
			given()
			.contentType("application/json")
			//.pathParam("MyPath", "api")
			//.pathParam("MyPath1", "users")
			.queryParam("page", 2)
			.header("x-api-key","reqres-free-v1")
			
			.when()
			//.get(base_url)
			
			.then()
			.statusCode(anyOf(equalTo(201),equalTo(200)))
			.log().all()
			;

		}
			
	//	@Test(priority=6)
		void PostRequestusingExternalJSONFile1() throws FileNotFoundException
		{
			RestAssured.baseURI = "https://reqres.in/api/users";
			
			File f=new File(".\\Createrequest.json");
			FileReader fr=new FileReader(f);
			JSONTokener jt=new JSONTokener(fr);
			JSONObject req=new JSONObject(jt);

			
			id=given()
			.contentType("application/json")
			.header("x-api-key","reqres-free-v1")
			.body(req.toString()) 
			//.pathParam("MyPath", "api")
			//.pathParam("MyPath1", "users")
			
			
			.when()
			.post("")
			.jsonPath().getInt("id")
			//.then()
			//.log().all()
			;
			
		}
		
		
		//@Test(priority=7,dependsOnMethods = {"PostRequestusingExternalJSONFile1"})
		void GetUser()
		{
			RestAssured.baseURI = "https://reqres.in/api/users";
			//https://reqres.in/api/users/2
		
			given()
			.contentType("application/json")
			.header("x-api-key","reqres-free-v1")
			//.pathParam("MyPath", "api")
			//.pathParam("MyPath1", "users")
			.queryParam("id")
			
			.when()
			.get("")
			
			.then()
			.statusCode(anyOf(equalTo(201),equalTo(200)))
			.log().all()
			;

		}
		//https://reqres.in/api/users/2
	//	@Test(priority=8,dependsOnMethods = {"GetUser"})
		void UpdateUser() throws FileNotFoundException
		{
			RestAssured.baseURI = "https://reqres.in/api/users";
			
			File f=new File(".\\UpdateRequest.json");
			FileReader fr=new FileReader(f);
			JSONTokener jt=new JSONTokener(fr);
			JSONObject req=new JSONObject(jt);
			
			
			
			given()
			.contentType("application/json")
			.header("x-api-key","reqres-free-v1")
			.body(req.toString())
			//.pathParam("MyPath", "api")
			//.pathParam("MyPath1", "users")
			
			.when()
			.put("/+id")
			
			.then()
			.statusCode(anyOf(equalTo(201),equalTo(200)))
			.log().all()
			;

		}


	//	@Test(priority=9,dependsOnMethods = {"UpdateUser"})
		void DeleteUser()
		{
			RestAssured.baseURI = "https://reqres.in/api/users";
			
		
			given()
			.contentType("application/json")
			.header("x-api-key","reqres-free-v1")
			//.pathParam("MyPath", "api")
			//.pathParam("MyPath1", "users")
			
			.when()
			.delete("/+id")
			
			.then()
			.statusCode(anyOf(equalTo(204),equalTo(200)))
			.log().all()
			;

		}
		
		@Test
		void testJsonPayload()
		{
			
			//RestAssured.baseURI="https://reqres.in/api/users";
			
			String payload="{\r\n"
					+ "    \"name\": \"Madhan Kumar\",\r\n"
					+ "    \"job\": \"Automation Test Engineer\",\r\n"
					+ "    \"location\": \"Chennai\",\r\n"
					+ "    \"phone\": \"9999999999\",\r\n"
					+ "    \"courses\": [\r\n"
					+ "        \"Java\",\r\n"
					+ "        \"RestAssured\",\r\n"
					+ "		\"C\",\r\n"
					+ "		\"C++\",\r\n"
					+ "		\".Net\",\r\n"
					+ "		\"Azure Devops\"\r\n"
					+ "    ]\r\n"
					+ "	\r\n"
					+ "}";
			
			
				given()
				.contentType(ContentType.JSON)
				.header("x-api-key","reqres-free-v1")
				.body(payload)
				
				.when()
				.post("https://reqres.in/api/users")
				.then()
				.log().all()
				.statusCode(201)
				;
			

			
		}
		
	
	
	}

	
	
	