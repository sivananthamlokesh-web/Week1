package dummyAPI;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateRecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String body=MethodKeyValue.methodval();

		
		
	
		RestAssured.given().contentType(ContentType.JSON).body(body)
		
		
		
		
		
		
		
		
		.when()
		  .post("https://dummy.restapiexample.com/api/v1/create")
		
		
		
		
		
		
		.then().statusCode(200).log().all();

	}

}
