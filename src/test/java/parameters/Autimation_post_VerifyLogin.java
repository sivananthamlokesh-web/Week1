package parameters;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class Autimation_post_VerifyLogin {

    @Test
    public void verifyLoginWithInvalidDetails() {
        RestAssured.given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("email", "tryhgfghf@gmail.com.com")
                .formParam("password", "67324672")
        .when()
                .post("https://automationexercise.com/api/verifyLogin")
        .then()
                .log().all();
    }
}