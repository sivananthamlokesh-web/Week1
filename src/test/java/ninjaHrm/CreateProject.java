package ninjaHrm;

import java.io.File;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateProject {
public static String Baseurl="http://49.249.28.218:8091";
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		
//		String body = "{\n" +
//				"  \"createdBy\": \"Loki1\",\n" +
//				"  \"projectName\": \"EcommerceAPI1\",\n" +
//				"  \"status\": \"Completed\",\n" +
//				"  \"teamSize\": 0\n" +
//				"}";
//		
//		//precondition
		
		
		File body = new File("src/test/resources/CreateProject_data.json");
	RestAssured.given().contentType(ContentType.JSON).body(body)
		
	
		
		
		
		
		
		//HTTP methods
		
		.when()
		   .post("http://49.249.28.218:8091/addProject")
		
		
		//Response
		.then()
           .statusCode(201)
             .log().all();
	}

}
