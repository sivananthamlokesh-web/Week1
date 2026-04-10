package parameters;

import org.apache.http.entity.ContentType;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class AutomationPostRegistration {
@Test


public void createUserAccount() {
	RestAssured.given().
	formParam("name", "Lokesh")
.formParam("email", "Cricketlokesh75@gmail.com")
.formParam("password", "12345")
.formParam("title", "RCB")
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



.when().post(" https://automationexercise.com/api/createAccount")


.then().log().all();
	
	
}
}
