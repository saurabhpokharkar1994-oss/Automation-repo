package Day1;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*; 
import org.json.JSONObject;

public class POJOReqNew {
	String token = "eyJhbGciOiJIUzUxMiJ9.eyJyb2xlcyI6W3siYXV0aG9yaXR5IjoiUk9MRV9TVVBFUkFETUlOIn1dLCJzdWIiOiJzdXBlcmFkbWluIiwiaWF0IjoxNzUzMzc0NzU5LCJleHAiOjE3NTMzNzgzNTl9.XoN1eLUpvpJkniSfEAjzZrM4Du_iGvJDKMqyWDaPRX3cwdU8s9tx7zLR5Mn2FqctNDuHFoaqvYYvGdZf2_5U5Q";
    int restid;
@Test(priority=1)
public void createRestaurant()
{
	POJOclass data=new POJOclass();
	data.setName("Saamudra");
	data.setLocation("BMCC");
	data.setDescription("A great place for food");
	data.setContactNumber("906654313");
	data.setCuisineType("INDIAN");
	data.setIsActive("true");
	data.setHygieneStatus("Certified");
	data.setRating("4.5");
	

       restid= given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(data)

                .when()
                .post("http://localhost:8080/api/restaurants/create")

                .then()
                .statusCode(200)
                .log().all()
                .extract()
                .jsonPath().getInt("id");
       
        System.out.println("Restaurant Created successfully !" +restid);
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
