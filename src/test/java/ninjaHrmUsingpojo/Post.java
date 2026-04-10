package ninjaHrmUsingpojo;
import pojo.CreateProject;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import org.testng.annotations.Test;

public class Post {
	
	
	@Test
	
	public void createProject() {
		CreateProject cr=new CreateProject("Loki54321","WhislePoduu","Completed",0);
		RestAssured.given().contentType(ContentType.JSON).body(cr)
		
		
		
		
		
		
		
		//HTTP methods
		
		.when()
		   .post("http://49.249.28.218:8091/addProject")
		
		
		//Response
		.then()
           .statusCode(201)
             .log().all();
	}

}





