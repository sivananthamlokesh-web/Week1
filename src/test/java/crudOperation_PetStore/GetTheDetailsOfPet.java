package crudOperation_PetStore;

import io.restassured.RestAssured;

public class GetTheDetailsOfPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    //pre conditions
		RestAssured.given()
		
		
		//HTTP Method
		.when()
		   .get("https://petstore.swagger.io/v2/pet/1")
		   
		   
		   //Response
		   .then()
		     .statusCode(200)
		         .log().all();
	}

}
