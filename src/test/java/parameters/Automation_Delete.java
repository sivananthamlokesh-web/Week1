package parameters;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class Automation_Delete {

@Test
public void getUserDetails() {

    RestAssured.given()
        .queryParam("email", "cricketlokesh75@gmail.com")
        .queryParam("password", "12345")

    .when()
        .get("https://automationexercise.com/api/deleteAccount")

    .then()
        .log().all();
}
}