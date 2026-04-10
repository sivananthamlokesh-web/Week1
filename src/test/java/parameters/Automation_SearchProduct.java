package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Automation_SearchProduct {

	@Test
	
	
	
	public void searchprod(){
		RestAssured.given().formParam("search_product","tshirt")
		
		
		.when().post(" https://automationexercise.com/api/searchProduct")
		
		
		.then().log().all();
	}
}
