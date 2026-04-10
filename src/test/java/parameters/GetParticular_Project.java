package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import ninjaHrm.CreateProject;

public class GetParticular_Project {

	@Test
	
	public void getParticularProjectById() {
		//pre conditions
		RestAssured.given()
		   .pathParam("projectId","NH_PROJ_")
		
		//HTTP Method
		.when()
		   .get("http://49.249.28.218:8091/project/{projectId}")
		   
		   
		   //Response
		   .then()
		         .log().all();
	}
	}

