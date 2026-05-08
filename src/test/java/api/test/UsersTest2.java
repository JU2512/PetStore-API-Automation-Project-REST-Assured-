package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UsersTest2 {
public Logger logger;
	
	
	Faker fake;
	User userdata;
	
	@BeforeClass
	void generateData()
	{
		fake=new Faker();
		userdata=new User();
		
		userdata.setId(fake.idNumber().hashCode());
		userdata.setUsername(fake.name().username());
		userdata.setFirstName(fake.name().firstName());
		userdata.setLastName(fake.name().lastName());
		userdata.setEmail(fake.internet().safeEmailAddress());
		userdata.setPassword(fake.internet().password(5,10));
		userdata.setPhone(fake.phoneNumber().cellPhone());
		logger=LogManager.getLogger(this.getClass());
		logger.debug("debugging------");
	}
	
	@Test(priority=1)
	void testPostUser()
	{
		
	  logger.info("-----------Creating User------------");
	  Response response=UserEndpoints2.createUser(userdata);
	  response.then().log().all();
	  
	  Assert.assertEquals(response.getStatusCode(),200);
	  logger.info("-----------User Created------------");
	}
	
	@Test(priority=2)
	void testGetUser()
	{   
		
		logger.info("-----------getting user info of a particular user------------");
		Response response=UserEndpoints2.getUser(this.userdata.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
	}
	
	@Test(priority=3)
	void testUpdateUser()
	{
		userdata.setFirstName(fake.name().firstName());
		userdata.setLastName(fake.name().lastName());
		userdata.setEmail(fake.internet().safeEmailAddress());
		
		Response response=UserEndpoints2.updateUser(this.userdata.getUsername(),userdata);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		
		Response responseAfterUpdate=UserEndpoints2.getUser(this.userdata.getUsername());
		responseAfterUpdate.then().log().all();
		
		logger.info("-----------User details updated------------");
	}
	
	@Test(priority=4)
	void testDeleteUser()
	{
		Response response=UserEndpoints2.deleteUser(this.userdata.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),204);
		logger.info("-----------User Deleted------------");
		
	}
	

}
