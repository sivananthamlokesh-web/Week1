package AirportGap;

import io.restassured.RestAssured;

public class GenerateToken {

	public static void main(String[] args) {

		RestAssured.given()
		        .contentType("application/x-www-form-urlencoded")
		        .formParam("email", "cricketlokesh75@gmail.com")
		        .formParam("password", "Virat#@18")

		.when()
		        .post("https://airportgap.com/api/tokens")

		.then()
		        .statusCode(200)
		        .log().all();
	}
}