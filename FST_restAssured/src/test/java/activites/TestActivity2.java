package activites;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.HashMap;

import org.hamcrest.Matchers;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class TestActivity2 {
//common specifications objects
	RequestSpecification requestSpec;
	ResponseSpecification responseSpec;
	//variable 
	String petId;
	
	
	//Setup function 
	@BeforeClass
	public void setUp() {
		requestSpec = new RequestSpecBuilder()
				.setBaseUri("https://api.petstoreapi.com/v1/pets")
				.addHeader("Authorization" , "Bearer vfgewhvfwegcvweh")
				.addHeader("Content-Type","application/json")
				.addHeader("X-Tenant-ID"," 550e8400-e29b-41d4-a716-446655440000")
				.build();
		
		
		responseSpec = new ResponseSpecBuilder()
				.expectBody("name",Matchers.equalTo("Riley"))
				.expectResponseTime(Matchers.lessThanOrEqualTo(3000L)).build();
	}
	@Test(priority=1)
	//post reuest
	public void postRequest() {
		
		//json file
		File inputFile = new File("src/test/resources/pet.json");
		
		//given 
		Response response = given().relaxedHTTPSValidation()
		.baseUri("https://api.petstoreapi.com/v1/pets")
		.spec(requestSpec)
		.body(inputFile).log().all()
		//when                                                        
		.when().post();
		
		this.petId=response.then().extract().path("id");  
		//responsble 
		response.then().log().all()
		.statusCode(201)
		.spec(responseSpec);
	}
	
	@Test(priority=2)
	public void getRequestOfTestParam() {
			given().relaxedHTTPSValidation()
			.spec(requestSpec)
			.pathParams("id", this.petId)
			.log().all()
			//sending a get response
			.when()
			.get("/{id}")
			//response specfication
			.then()
			.log().all()
			.statusCode(200).spec(responseSpec);
	}
	
	@Test(priority=3)
	public void deleteRequestOfTestParam() {
			given().relaxedHTTPSValidation()
			.spec(requestSpec)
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
