package parameters;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class UpdateUsingFormParam {

    @Test
    
    public void updatePet() {

        RestAssured
        .given()
            .pathParam("petId", 103)
            .formParam("name", "Rocky")
            .formParam("status", "available")

        .when()
            .post("https://petstore.swagger.io/v2/pet/{petId}")

        .then()
            .log().all();
    }
}