package parameters;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Automation_loginwithvalidDetails {

    @Test
    public void verifyLoginWithValidDetails() {

        given()
               
                .formParam("email","cricketlokesh75@gmail.com")
                .formParam("password","12345")
        .when()
                .post("https://automationexercise.com/api/verifyLogin")
        .then()
                .statusCode(200)
                .log().all();
    }
}