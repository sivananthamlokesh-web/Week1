package AirportGap;

import io.restassured.RestAssured;

public class CreateFavorite {

	public static void main(String[] args) {

		String token = "cAM43HWVpB7iw7C4dSFGzPSe";

		RestAssured.given()
			.header("Authorization", "Token " + token)
			.contentType("application/x-www-form-urlencoded")
			.formParam("airport_id", "KIX")
			.formParam("note", "Nice airport")
		.when()
			.post("https://airportgap.com/api/favorites")
		.then()
			.log().all();
	}
}