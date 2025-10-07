package Day1;
 
import static io.restassured.RestAssured.*;
import java.io.File;
import org.testng.annotations.Test;

public class UsingExternalJson {
	  String token = "eyJhbGciOiJIUzUxMiJ9.eyJyb2xlcyI6W3siYXV0aG9yaXR5IjoiUk9MRV9TVVBFUkFETUlOIn1dLCJzdWIiOiJzdXBlcmFkbWluIiwiaWF0IjoxNzUzMzc0NzU5LCJleHAiOjE3NTMzNzgzNTl9.XoN1eLUpvpJkniSfEAjzZrM4Du_iGvJDKMqyWDaPRX3cwdU8s9tx7zLR5Mn2FqctNDuHFoaqvYYvGdZf2_5U5Q";
	    int restid;

	    @Test(priority = 1)
	    public void createRestaurant() {
	        File file = new File(".//External.jsonfile");

	        restid = given()
	                .contentType("application/json")
	                .body(file)

	        .when()
	                .post("http://localhost:8080/api/restaurants/create")

	        .then()
	                .statusCode(200)
	                .log().all()
	                .extract()
	                .jsonPath().getInt("id");

	        System.out.println("Restaurant created successfully from JSON file!");
	    }
	}

