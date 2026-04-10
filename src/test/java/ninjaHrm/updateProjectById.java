package ninjaHrm;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class updateProjectById {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String body = "{\n" +
				"  \"createdBy\": \"Loki2\",\n" +
				"  \"projectName\": \"EcommerceAPI2\",\n" +
				"  \"status\": \"Completed\",\n" +
				"  \"teamSize\": 0\n" +
				"}";
		
		//precondition
		RestAssured.given().contentType(ContentType.JSON).body(body)
		
		
		
		
		
		
		
		//HTTP methods
		
		.when()
		   .put("http://49.249.28.218:8091/project/NH_PROJ_2944")
		
		
		//Response
		.then()
           .statusCode(200)
             .log().all();
	}}