package api.test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTests {

	@Test(priority=1,dataProvider="Data",dataProviderClass=DataProviders.class)
	void testPostUser(String userid,String userName,String fname,String lname,String email,String pass,String ph) {
		User userdata=new User();
		userdata.setId(Integer.parseInt(userid));
		userdata.setUsername(userName);
		userdata.setFirstName(fname);
		userdata.setLastName(lname);
		userdata.setEmail(email);
		userdata.setPassword(pass);
		userdata.setPhone(ph);
		
		Response response=UserEndpoints.createUser(userdata);
		
		Assert.assertEquals(response.statusCode(),200);
		
	}
	
	
	@Test(priority=1,dataProvider="UserNames",dataProviderClass=DataProviders.class)
	void testDeleteUser(String userName)
	{
		Response res=UserEndpoints.deleteUser(userName);
		Assert.assertEquals(res.statusCode(),200);
		
	}
}
