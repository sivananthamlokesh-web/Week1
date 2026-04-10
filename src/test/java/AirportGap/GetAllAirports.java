package AirportGap;

import io.restassured.RestAssured;

public class GetAllAirports {

	public static void main(String[] args) {

		RestAssured.given()

		.when()
		    .get("https://airportgap.com/api/airports")

		.then()
		    .statusCode(200)
		    .log().all();
	}
}