package com.RestAssuredDay1;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;

public class HttpRequests {
	int id;
	
	@Test(priority=1)
	public void getUsers() {
		
		String apiKey = "reqres-free-v1"; // Replace with your actual API key
        String baseUrl = "https://reqres.in/"; // Replace with your API base URL
        String endpoint = "/api/users?page=2"; // Replace with your API endpoint
		
		given()
		.baseUri(baseUrl)
		.header("X-API-KEY",apiKey)
		.contentType("application/json")
	
		
		.when()
		.get("https://reqres.in/api/users?page=2")
		
		.then()
		.statusCode(200)
		.body("page", equalTo(2))
		.body("total", equalTo(12))
		.log().all();
	}
	@Test(priority=2)
	public void createUsers() {
		
		String apiKey = "reqres-free-v1"; // Replace with your actual API key
        String baseUrl = "https://reqres.in/"; // Replace with your API base URL
        String endpoint = "/api/users"; // Replace with your API endpoint
        
        HashMap data=new HashMap();
        data.put("name", "Hamid");
        data.put("job", "SDET");
		
		id=given()
		.baseUri(baseUrl)
		.header("X-API-KEY",apiKey)
		.contentType("application/json")	
		.body(data)
		
		.when()
		.post("https://reqres.in/api/users")
		.jsonPath().getInt("id");
		
		//.then()
		//.statusCode(201)		
		//.log().all();
		System.out.println("This is CreateUser Method");
		System.out.println("This is the ID after postMethod :"+id);
	}
	
	@Test(priority=3, dependsOnMethods= {"createUsers"})
	public void updateUsers() {
		
		String apiKey = "reqres-free-v1"; // Replace with your actual API key
        String baseUrl = "https://reqres.in/"; // Replace with your API base URL
        String endpoint = "/api/users/"+id; // Replace with your API endpoint
        
        HashMap data=new HashMap();
        data.put("name", "Adam");
        data.put("job", "HR");
		
		given()
		.baseUri(baseUrl)
		.header("X-API-KEY",apiKey)
		.contentType("application/json")	
		.body(data)
		
		.when()
		.put("https://reqres.in/api/users/"+id)
		
		.then()
		.statusCode(200)		
		.log().all();
		System.out.println("This is updateUser Method");
	}
	
	@Test(priority=4, dependsOnMethods= {"createUsers"})
	public void deleteUser() {
		String apiKey = "reqres-free-v1"; // Replace with your actual API key
        String baseUrl = "https://reqres.in/"; // Replace with your API base URL
        String endpoint = "/api/users/"+id; // Replace with your API endpoint
        
    	given()
		.baseUri(baseUrl)
		.header("X-API-KEY",apiKey)
		.contentType("application/json")
		
		.when()
		.delete("https://reqres.in/api/users/"+id)
		
		.then()
		.statusCode(204);
    	System.out.println("This is deleteUser Test :");
        
	}
	

}
