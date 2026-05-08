package api.test;

import com.github.javafaker.Faker;

import api.endpoints.PetEndpoints;
import api.payload.Category;
import api.payload.Pet;
import api.payload.Tag;
import io.restassured.response.Response;

import java.util.Arrays;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PetTests {
	
	Faker fake;
	static Pet pet;
	
	@BeforeClass
	public static void generatePetdata() {

        Faker faker = new Faker();

        // Category
        Category category = new Category();
        category.setId(faker.number().numberBetween(1, 100));
        category.setName(faker.animal().name());

        // Tag
        Tag tag = new Tag();
        tag.setId(faker.number().numberBetween(1, 100));
        tag.setName(faker.lorem().word());

        // Pet
        pet = new Pet();
        pet.setId(faker.number().numberBetween(1, 1000));
        pet.setName(faker.name().firstName());
        pet.setCategory(category);
        pet.setPhotoUrls(Arrays.asList(faker.internet().url()));
        pet.setTags(Arrays.asList(tag));
        pet.setStatus("available");
        
    }
	
	@Test(priority=1)
	void testPetPostUrl()
	{
	  Response res=PetEndpoints.createPet(pet);
	  res.then().log().all();
	  Assert.assertEquals(res.getStatusCode(),200);
		
	}
	
	@Test(priority=2)
	void testPetGetUrl()
	{
		Response res=PetEndpoints.getPet(pet,pet.getId());
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(),200);
		
	}
	
	@Test(priority=3)
	void testPetDeleteUrl()
	{
		Response res=PetEndpoints.deletePet(pet,pet.getId());
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(),200);
	}

}
