package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetPetStatus_UsingQueryParamter {

    @Test
    
    public void getPetUsingQueryParam() {
        
        RestAssured
        .given()
            .queryParam("status", "available")
        
        .when()
            .get("https://petstore.swagger.io/v2/pet/findByStatus")
        
        .then()
            .log().all();
    }
}
