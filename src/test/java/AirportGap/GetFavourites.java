package AirportGap;

import io.restassured.RestAssured;

public class GetFavourites {

	public static void main(String[] args) {

		String token = "cAM43HWVpB7iw7C4dSFGzPSe";

		RestAssured.given()
		    .header("Authorization", "Token " + token)

		.when()
		    .get("https://airportgap.com/api/favorites")

		.then()
		    .statusCode(200)
		    .log().all();
	}
}