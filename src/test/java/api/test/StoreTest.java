package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndpoints;
import api.payload.Store;
import io.restassured.response.Response;

public class StoreTest {
	static Faker fake;
	static Store payload;
	
	@BeforeClass
	public static void generatedata()
	{
		fake=new Faker();
		payload=new Store();
		
		payload.setId(fake.number().numberBetween(1, 1000));
        payload.setPetId(fake.number().numberBetween(1, 500));
        payload.setQuantity(fake.number().numberBetween(1, 10));

        // Random future date in ISO format
        payload.setShipDate("2026-05-06T14:33:49.557Z");

        // Random order status
        String[] status = {"placed", "approved", "delivered"};
        payload.setStatus(status[fake.random().nextInt(status.length)]);

        payload.setComplete(fake.bool().bool());		
		
	}
	
	
	@Test(priority=1)
	void testCreateOrder()
	{
		Response res=StoreEndpoints.createOrder(payload);
		Assert.assertEquals(res.getStatusCode(),200);
		
	}
	
	@Test(priority=2)
	 void testgetOrder()
	 {
		Response res=StoreEndpoints.getPurchaseDetails(payload.getId());
		Assert.assertEquals(res.getStatusCode(),200);
	 
	 }
	
	@Test(priority=3)
	void testdeleteorder() {
		Response res=StoreEndpoints.deleteOrder(payload.getId());
		Assert.assertEquals(res.getStatusCode(),200);
	}
	 

}
