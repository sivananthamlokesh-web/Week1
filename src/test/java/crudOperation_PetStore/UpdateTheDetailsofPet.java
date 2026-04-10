package crudOperation_PetStore;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateTheDetailsofPet {
	
	public static void main(String[] args) {
		//body
		String body="{\n" +
				"  \"id\":9223372036854775807,\n" +
				"  \"category\": {\n" +
				"    \"id\": 0,\n" +
				"    \"name\": \"PET\"\n" +
				"  },\n" +
				"  \"name\": \"TOM\",\n" +
				"  \"photoUrls\": [\n" +
				"    \"string\"\n" +
				"  ],\n" +
				"  \"tags\": [\n" +
				"    {\n" +
				"      \"id\": 0,\n" +
				"      \"name\": \"string\"\n" +
				"    }\n" +
				"  ],\n" +
				"  \"status\": \"available\"\n" +
				"}";
		
		
		//preconditions
		RestAssured.given()
		         .contentType(ContentType.JSON).body(body)
		
		
		
		
		
		
		//HTTP Method
		.when()
		   .put("https://petstore.swagger.io/v2/pet")
		
		
		
		//Response Section
		   .then()
		     .statusCode(200)
		        .log().all();
	}

}
