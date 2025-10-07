package Day1;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class HTTPReq2 {
	String token = "eyJhbGciOiJIUzUxMiJ9.eyJyb2xlcyI6W3siYXV0aG9yaXR5IjoiUk9MRV9TVVBFUkFETUlOIn1dLCJzdWIiOiJzdXBlcmFkbWluIiwiaWF0IjoxNzUzMzY3NTM2LCJleHAiOjE3NTMzNzExMzZ9.u0P-kujEJzQelNe0OmQUykBysdZvmGp2K4hm9yvsd98OaUKUllZchCZHNHxs6yyxehuXty2QIBpNP5ijyba5EQ";
	@Test(priority = 1)
	public void TiffinoLogin() {
	    HashMap<String, String> data = new HashMap<>();
	    data.put("username","Vaibhav");
	    data.put("password","Vaibhav@2211");

	    given()
	        .contentType("application/json")
	        .body(data)
	    .when()
	        .post("http://localhost:8080/api/admin/login")
	    .then()
	        .statusCode(200)
	        .log().all();
	}


	@Test(priority = 2)
	public void GetAdmin() {
		
		HashMap hm = new HashMap();
		hm.put("adminId","1");
		
		given()
			.contentType("application/json")
			.body(hm)
	    	.header("Authorization", "Bearer " + token)
			

		.when()
			.get("http://localhost:8080/api/admin/getAdminById/1")

		.then()
			.statusCode(200)
			.log().all();
		
	}

	}

