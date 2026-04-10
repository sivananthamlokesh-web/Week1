package ninjaHrm;

import io.restassured.RestAssured;

public class Deleteprojectid {
	
		public static void main(String[] args) {
			// TODO Auto-generated method stub

			//pre conditions
					RestAssured.given()
					
					
					//HTTP Method
					.when()
					   .delete(CreateProject.Baseurl+"/project/NH_PROJ_2944")
					   
					   
					   //Response
					   .then()
					     .statusCode(204)
					         .log().all();
				}
		}




