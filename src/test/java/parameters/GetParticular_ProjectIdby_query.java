package parameters;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class GetParticular_ProjectIdby_query {

    @Test
    
    public void getProjectByQueryParam() {
        
        // Pre Conditions
        RestAssured
        .given()
            .queryParam("projectId", "NH_PROJ_")
        
        // HTTP Method
        .when()
            .get("http://49.249.28.218:8091/project")
        
        // Response
        .then()
            .log().all();
    }
}