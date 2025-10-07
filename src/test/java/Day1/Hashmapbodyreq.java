package Day1;
import static io.restassured.RestAssured.*;
import java.util.HashMap;
import org.testng.annotations.Test;

public class Hashmapbodyreq {
	
	String token ="eyJhbGciOiJIUzUxMiJ9.eyJyb2xlcyI6W3siYXV0aG9yaXR5IjoiUk9MRV9TVVBFUkFETUlOIn1dLCJzdWIiOiJzdXBlcmFkbWluIiwiaWF0IjoxNzUzMzY3NTM2LCJleHAiOjE3NTMzNzExMzZ9.u0P-kujEJzQelNe0OmQUykBysdZvmGp2K4hm9yvsd98OaUKUllZchCZHNHxs6yyxehuXty2QIBpNP5ijyba5EQ";
	int restid;
	
	@Test(priority=1)
	public void createRestaurant()
	{
	HashMap<String, Object> hm = new HashMap<>();
	hm.put("name","Vadeshwar");
	hm.put("location","FC Road");
	hm.put("description", "A great place for food");
	hm.put("contactNumber", "897654333");
	hm.put("cuisineType", "INDIAN");
	hm.put("isActive", true);
	hm.put("hygieneStatus","Certified");
	hm.put("rating",4.5);
     
	
	restid = given()
			.contentType("application/json")
			.body(hm)
		
		.when()
			.post("http://localhost:8080/api/restaurants/create")
			
		.then()
			.statusCode(200)
			.log().all()
			.extract()
			.jsonPath().getInt("id");
		
		System.out.println("Restaurant created successfully !");
	}
	
	@Test(priority=2, dependsOnMethods= {"createRestaurant"})
	public void findRestaurant() {
		given()
			
		.when()
			.get("http://localhost:8080/api/restaurants/"+ restid)
			
		.then()
			.statusCode(200)
			.log().all();
		
		System.out.println("Restaurant fetched successfully !");
		
  }
	
	@Test(priority=3, dependsOnMethods= {"findRestaurant"})
	public void updateRestaurant() {
		
		HashMap<String, Object> hm1 = new HashMap<>();
		hm1.put("name", "Saurabh");
		hm1.put("location", "MancharRoad");
		hm1.put("description", "Very Nice Product ");
		hm1.put("contactNumber", "7709902015");
		hm1.put("cuisineType", "INDIAN");
		hm1.put("isActive", true);
		hm1.put("hygieneStatus", "Certified");
		hm1.put("rating", 4.5);
 
	

		 given()
       	.contentType("application/json")
       	.header("Authorization", "Bearer " + token)
       	.body(hm1)
       	
       .when()
       	.put("http://localhost:8080/api/restaurants/update/"+ restid)
       	
       .then()
       	.statusCode(200)
       	.log().all();
	      
	      System.out.println("Restaurant updated successfully !");
		
	}
	
	@Test(priority=4)
	public void deleteRestaurant() {
		
		given()
			.contentType("application/json")
			.header("Authorization", "Bearer " + token)
		
		.when()
			.delete("http://localhost:8080/api/restaurants/delete/"+ restid)
			
		.then()
		.statusCode(200)
   	.log().all();
   
		System.out.println("Restaurant deleted successfully !");
	}

}
