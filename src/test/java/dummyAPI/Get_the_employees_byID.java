package dummyAPI;

import io.restassured.RestAssured;

public class Get_the_employees_byID {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    //pre conditions
		RestAssured.given()
		
		
		//HTTP Method
		.when()
		   .get("https://dummy.restapiexample.com/api/v1/employee/18")
		   
		   
		   //Response
		   .then()
		     .statusCode(200)
		         .log().all();
	}

}


