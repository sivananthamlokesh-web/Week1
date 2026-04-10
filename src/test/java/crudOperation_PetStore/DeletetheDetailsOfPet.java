package crudOperation_PetStore;

import io.restassured.RestAssured;

public class DeletetheDetailsOfPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//pre conditions
				RestAssured.given()
				
				
				//HTTP Method
				.when()
				   .delete("https://petstore.swagger.io/v2/pet/9223372036854775807")
				   
				   
				   //Response
				   .then()
				     .statusCode(200)
				         .log().all();
			}
	}


