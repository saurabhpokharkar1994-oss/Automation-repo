package Day1;
import static io.restassured.RestAssured.*;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class Orgjsonrequest {
	String token = "eyJhbGciOiJIUzUxMiJ9.eyJyb2xlcyI6W3siYXV0aG9yaXR5IjoiUk9MRV9TVVBFUkFETUlOIn1dLCJzdWIiOiJzdXBlcmFkbWluIiwiaWF0IjoxNzUzMzM2Mzk5LCJleHAiOjE3NTMzMzk5OTl9.2-tGEPHkh3X1NfNSTgQYOBlPDGfFpjtbJulCptsIcWQVrQjtgqHoltqcSU7azrCZqbb-zbYEiE1dz4wqFjmgmQ";
    int restid;
 
    @Test(priority = 1)
    public void createRestaurant() {
 
       
        JSONObject json = new JSONObject();
        json.put("name", "Vadeshwar");
        json.put("location", "FC Road");
        json.put("description", "A great place for food");
        json.put("contactNumber", "897654333");
        json.put("cuisineType", "INDIAN");
        json.put("isActive", true);
        json.put("hygieneStatus", "Certified");
        json.put("rating", 4.5);
 
        restid = given()
                .contentType("application/json")
                .body(json.toString())
 
                .when()
                .post("http://localhost:8080/api/restaurants/create")
 
                .then()
                .statusCode(200)
                .log().all()
                .extract()
                .jsonPath().getInt("id");
 
        System.out.println("Restaurant created successfully !");
    }
 
   // @Test(priority = 2, dependsOnMethods = {"createRestaurant"})
    public void findRestaurant() {
        given()
 
                .when()
                .get("http://localhost:8080/api/restaurants/" + restid)
 
                .then()
                .statusCode(200)
                .log().all();
 
        System.out.println("Restaurant fetched successfully !");
    }
 
   // @Test(priority = 3, dependsOnMethods = {"findRestaurant"})
    public void updateRestaurant() {
 
        
        JSONObject json = new JSONObject();
        json.put("name", "Samudra");
        json.put("location", "MMCC");
        json.put("description", "A great place for food");
        json.put("contactNumber", "996654313");
        json.put("cuisineType", "INDIAN");
        json.put("isActive", true);
        json.put("hygieneStatus", "Certified");
        json.put("rating", 4.5);
 
        given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(json.toString())
 
                .when()
                .put("http://localhost:8080/api/restaurants/update/" + restid)
 
                .then()
                .statusCode(200)
                .log().all();
 
        System.out.println("Restaurant updated successfully !");
    }
 
    @Test(priority =2)
    public void deleteRestaurant() {
 
        given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
 
                .when()
                .delete("http://localhost:8080/api/restaurants/delete/" + restid)
 
                .then()
                .statusCode(200)
                .log().all();
 
        System.out.println("Restaurant deleted successfully !");
    }
 

}
