package api.endpoints;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.Store;
import io.restassured.response.Response;


public class StoreEndpoints {

	public static Response createOrder(Store payload)
	{
		Response res=given()
			.contentType("application/json")
			.accept("application/json")
			.body(payload)
		.when()
			.post(Routes.store_post_url);
		return res;
	}
	public static Response getPurchaseDetails(int OrderId)
	{
		Response res=given()
			.pathParam("orderId",OrderId)
		.when()
			.get(Routes.store_get_url);
		return res;
	}
	
	public static Response deleteOrder(int OrderId)
	{
		Response res=given()
			.pathParam("orderId",OrderId)
		.when()
			.delete(Routes.store_delete_url);
		return res;
	}
}
