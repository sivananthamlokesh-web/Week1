package NinjaHrmusingFiles;

import java.io.File;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class updateProjectById {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		File body =new File("src/test/resources/UpdateProject_data.json");
		
		//precondition
		RestAssured.given().contentType(ContentType.JSON).body(body)
		
		
		
		
		
		
		
		//HTTP methods
		
		.when()
		   .put("http://49.249.28.218:8091/project/NH_PROJ_3344")
		
		
		//Response
		.then()
           .statusCode(200)
             .log().all();
	}}
