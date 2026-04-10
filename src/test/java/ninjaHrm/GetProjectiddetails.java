package ninjaHrm;

import io.restassured.RestAssured;

public class GetProjectiddetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//pre conditions
				RestAssured.given()
				
				
				//HTTP Method
				.when()
				   .get(CreateProject.Baseurl+"/project/NH_PROJ_2944")
				   
				   
				   //Response
				   .then()
				     .statusCode(200)
				         .log().all();
			}

	}


