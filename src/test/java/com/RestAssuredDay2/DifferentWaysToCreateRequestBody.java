package com.RestAssuredDay2;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
//import net.minidev.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;



import static org.hamcrest.Matchers.*;


public class DifferentWaysToCreateRequestBody {
	@Test
	public void testPostUsingHashMap() {
		
		String apiKey = "reqres-free-v1"; // Replace with your actual API key
        String baseUrl = "https://reqres.in/"; // Replace with your API base URL
        String endpoint = "/api/users"; // Replace with your API End point
		
		HashMap data = new HashMap();
		data.put("name", "Rimi");
		data.put("job", "Tester");
		
		given()
		.baseUri(baseUrl)
		.header("X-API-KEY",apiKey)
		.contentType("application/json")
		.body(data)
		
		.when()
		.post("https://reqres.in/api/users")
		
		.then()
		.statusCode(201)
		.log().all();
		System.out.println("This is postMethod with HashMap");		
	}
	
	// create request body using org.json library
	
	@Test
	public void testPostUsingJsonLib() {
		
		String apiKey = "reqres-free-v1"; // Replace with your actual API key
        String baseUrl = "https://reqres.in/"; // Replace with your API base URL
        String endpoint = "/api/users"; // Replace with your API End point
		
		JSONObject data=new JSONObject();
		data.put("name", "BatMan");
		data.put("job", "SM");
		
		given()
		.baseUri(baseUrl)
		.header("X-API-KEY",apiKey)
		.contentType("application/json")
		.body(data.toString())
		
		.when()
		.post("https://reqres.in/api/users")
		
		.then()
		.statusCode(201)
		.log().all();
		System.out.println("This is postMethod with Json Library");
	}
	
	// create request body using pojo class
	
	@Test
	public void testPostUsingPojoClass() {
		
		String apiKey = "reqres-free-v1"; // Replace with your actual API key
        String baseUrl = "https://reqres.in/"; // Replace with your API base URL
        String endpoint = "/api/users"; // Replace with your API End point
		
		PojoPostRequest data = new PojoPostRequest();
		data.setName("Robin");
		data.setJob("Manager");
		
		given()
		.baseUri(baseUrl)
		.header("X-API-KEY",apiKey)
		.contentType("application/json")
		.body(data)
		
		.when()
		.post("https://reqres.in/api/users")
		
		.then()
		.statusCode(201)
		.log().all();
		System.out.println("This is postMethod with Pojo Class");		
	}
	
	//Create request body using external JSON file
	
	@Test
	public void testPostUsingExternalJsonFile() throws FileNotFoundException {
		// First we need to open the file
		
		String apiKey = "reqres-free-v1"; // Replace with your actual API key
        String baseUrl = "https://reqres.in/"; // Replace with your API base URL
        String endpoint = "/api/users"; // Replace with your API End point
		
		File f= new File("src/test/java/com/RestAssuredDay2/Body.json");
		FileReader fr=new FileReader(f);
		JSONTokener jt= new JSONTokener(fr);
		
		JSONObject data=new JSONObject(jt);
		
		given()
		.baseUri(baseUrl)
		.header("X-API-KEY",apiKey)
		.contentType("application/json")
		.body(data.toString())
		
		.when()
		.post("https://reqres.in/api/users")
		
		.then()
		.statusCode(201)
		.log().all();
		System.out.println("This is postMethod with External JSON File");
		
	}
	


}
