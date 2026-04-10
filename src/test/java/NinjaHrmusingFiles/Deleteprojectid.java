package NinjaHrmusingFiles;

import io.restassured.RestAssured;
import ninjaHrm.CreateProject;


public class Deleteprojectid {
	
		public static void main(String[] args) {
			// TODO Auto-generated method stub

			//pre conditions
					RestAssured.given()
					
					
					//HTTP Method
					.when()
					   .delete(CreateProject.Baseurl+"/project/NH_PROJ_3344")
					   
					   
					   //Response
					   .then()
					     .statusCode(204)
					         .log().all();
				}
		}





