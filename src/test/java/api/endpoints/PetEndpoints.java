package api.endpoints;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.Pet;

public class PetEndpoints {
public static Response createPet(Pet payload)
{
	Response res=given()
		.contentType("application/json")
		.accept("application/json")
		.body(payload)
	.when()
		.post(Routes.pet_post_url);
	return res;
}

public static Response getPet(Pet payload,int petId)
{
	Response res=given()
		.pathParam("petId",petId)
	.when()
		.get(Routes.pet_get_url);
	
	return res;
}
public static Response deletePet(Pet payload,int petId)
{
	Response res=given()
			.pathParam("petId",petId)
	.when()
		.delete(Routes.pet_delete_url);
	
	return res;
}

}