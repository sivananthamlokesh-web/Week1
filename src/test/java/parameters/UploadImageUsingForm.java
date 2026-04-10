package parameters;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import java.io.File;

public class UploadImageUsingForm {

    @Test
    
    public void uploadImage() {

        RestAssured
        .given()
            .pathParam("petId", 103)
            .formParam("additionalMetadata", "Pet Image")
            .multiPart("file", new File("C:\\Users\\lokesh\\OneDrive\\Pictures\\Saved Pictures\\jerry.webp"))
        .when()
            .post("https://petstore.swagger.io/v2/pet/{petId}/uploadImage")

        .then()
            .log().all();
    }
}
