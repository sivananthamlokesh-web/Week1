package PetStore;
import java.io.File;
import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class CrudOperations {
	static String baseurl="https://petstore.swagger.io/v2";
	@Test
	
	
	public void CreateUser() {
		HashMap<String,Object> map =new HashMap();
		map.put("id", 0);
		map.put("username", "Lokesh56858");
		map.put("firstName", "Lokesh");
		map.put("lastName", "S");
		map.put("email", "cricketlokesh75@gmail.com");
		map.put("password", "Virat321");
		map.put("phone", "9361343128");
		map.put("userStatus", 0);
		
		
		given()
		   .contentType(ContentType.JSON).body(map)
		   
		   
		.when()
		   .post(baseurl+"/user/CreateWithList")
		   
		   
	 .then().log().all().assertThat().statusCode(200).body("firstname", equalTo("Lokesh")).body("lastName",equalTo("S"));
	}

}
