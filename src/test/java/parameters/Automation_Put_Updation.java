package parameters;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class Automation_Put_Updation {

@Test
public void updateUserAccount() {

    RestAssured.given()
        .contentType("application/x-www-form-urlencoded")

        .formParam("name", "Lokesh")
        .formParam("email", "cricketlokesh856785675@gmail.com")
        .formParam("password", "12345874874")
        .formParam("title", "IPL")
        .formParam("birth_date", "09")
        .formParam("birth_month", "11")
        .formParam("birth_year", "2003")
        .formParam("firstname", "Lokesh")
        .formParam("lastname", "S")
        .formParam("company", "Capgemini")
        .formParam("address1", "Street 08")
        .formParam("address2", "Area 08")
        .formParam("country", "India")
        .formParam("zipcode", "600001")
        .formParam("state", "Tamil Nadu")
        .formParam("city", "Chennai")
        .formParam("mobile_number", "9361343128")

    .when()
        .put("https://automationexercise.com/api/updateAccount")

    .then()
        .statusCode(200)
        .log().all();
}
}