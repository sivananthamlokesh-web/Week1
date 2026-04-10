package dummyAPI;

import io.restassured.RestAssured;

public class Delete_the_Employee_record {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//pre conditions
				RestAssured.given()
				
				
				//HTTP Method
				.when()
				   .delete("https://dummy.restapiexample.com/api/v1/delete/2")
				   
				   
				   //Response
				   .then()
				     .statusCode(200)
				         .log().all();
			}
	}



