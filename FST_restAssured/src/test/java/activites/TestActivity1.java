package activites;
import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class TestActivity1 {
	String petId;

	//GET Https
	
	//Request specification
//	
//	@Test(priority=2)
//	public void getRequestOfQuery() {
//			given().relaxedHTTPSValidation()
//			.baseUri("https://api.petstoreapi.com/v1/pets?species=REPTILE&status=PENDING&limit=02")
//			.header("Authorization" , "Bearer vfgewhvfwegcvweh")
//			.queryParam("species","REPTILE")
//			.queryParam("status","PENDING")
//			.queryParam("limit",02)
//			.log().all()
//			//sending a get response
//			.when()
//			.get()
//			//response specfication
//			.then()
//			.log().all()
//			.statusCode(200);
//	}
//	
	
	@Test(priority=1)
	//post reuest
	public void postRequest() {
		
		
		HashMap<String,Object> reqBody=new HashMap<>();
		reqBody.put("name", "Hansel");
		reqBody.put("species", "CAT");
		reqBody.put("ageMonths", 18);
		reqBody.put("price", "1880.00");
		reqBody.put("currency", "INR");
		reqBody.put("status", "ADOPTED");
		//given 
		Response response = given().relaxedHTTPSValidation()
		.baseUri("https://api.petstoreapi.com/v1/pets")
		.header("Authorization" , "Bearer vfgewhvfwegcvweh")
		.header("Content-Type","application/json")
		.header("X-Tenant-ID"," 550e8400-e29b-41d4-a716-446655440000")
		.body(reqBody).log().all()
		//when
		.when().post();
		
		this.petId=response.then().extract().path("id");  
		//responsble 
		response.then().log().all()
		.statusCode(201)
		.body("name", Matchers.equalTo("Hansel"));
	}
	@Test(priority=2)
	public void getRequestOfTestParam() {
			given().relaxedHTTPSValidation()
			.baseUri("https://api.petstoreapi.com/v1/pets")
			.header("Authorization" , "Bearer vfgewhvfwegcvweh")
			.header("X-Tenant-ID"," 550e8400-e29b-41d4-a716-446655440000")
			.pathParams("id", this.petId)
			.log().all()
			//sending a get response
			.when()
			.get("/{id}")
			//response specfication
			.then()
			.log().all()
			.statusCode(200);
	}
	
	@Test(priority=3)
	public void deleteRequestOfTestParam() {
			given().relaxedHTTPSValidation()
			.baseUri("https://api.petstoreapi.com/v1/pets")
			.header("Authorization" , "Bearer vfgewhvfwegcvweh")
			.header("X-Tenant-ID"," 550e8400-e29b-41d4-a716-446655440000")
			.pathParams("id", this.petId)
			.log().all()
			//sending a get response
			.when()
			.delete("/{id}")
			//response specfication
			.then()
			.log().all()
			.statusCode(204);
	}
	
	

}
