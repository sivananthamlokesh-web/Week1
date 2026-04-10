package NinjaHrmusingFiles;

import java.io.File;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateProject {
	public static void main(String[] args) {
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

	


