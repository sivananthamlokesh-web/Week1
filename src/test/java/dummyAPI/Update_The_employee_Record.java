package dummyAPI;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Update_The_employee_Record {
	public static void main(String[] args) {

        String body = "{\n" +
                      "  \"name\": \"updatedTest\",\n" +
                      "  \"salary\": \"5000\",\n" +
                      "  \"age\": \"30\"\n" +
                      "}";

        RestAssured.given()
            .contentType(ContentType.JSON)
            .body(body)

        .when()
            .put("https://dummy.restapiexample.com/api/v1/update/21")

        .then()
            .statusCode(200)
            .log().all();
    }
}
