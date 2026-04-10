package crudOperation_PetStore;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class PostTheDetailsOfPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String body = "{\r\n"
        		+ "  \"id\": 0,\r\n"
        		+ "  \"category\": {\r\n"
        		+ "    \"id\": 0,\r\n"
        		+ "    \"name\": \"Hi\"\r\n"
        		+ "  },\r\n"
        		+ "  \"name\": \"Spike\",\r\n"
        		+ "  \"photoUrls\": [\"string\"],\r\n"
        		+ "  \"tags\": [{\"id\": 0,\"name\": \"aaaa\"}],\r\n"
        		+ "  \"status\": \"available\"\r\n"
        		+ "}";
		RestAssured.given().contentType(ContentType.JSON).body(body)
		
		
		
		.when()
		  .put("https://petstore.swagger.io/v2/pet")
		  
		  
		  
		  .then()
		     .statusCode(200)
		        .log().all();	}

}
