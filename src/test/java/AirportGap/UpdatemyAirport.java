package AirportGap;

import io.restassured.RestAssured;

public class UpdatemyAirport {

	public static void main(String[] args) {

		String token = "cAM43HWVpB7iw7C4dSFGzPSe";

		RestAssured.given()
		    .header("Authorization", "Bearer token=" + token)
		    .contentType("application/x-www-form-urlencoded")
		    .formParam("note", "My usual layover when visiting family")

		.when()
		    .patch("https://airportgap.com/api/favorites/44556")

		.then()
		    .statusCode(200)
		    .log().all();
	}
}