package parameters;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class Automation_GetusingByemail {

@Test
public void getUserDetails() {

    RestAssured.given()
        .queryParam("email", "cricketlokesh75@gmail.com")

    .when()
        .get("https://automationexercise.com/api/getUserDetailByEmail")

    .then()
        .log().all();
}
}