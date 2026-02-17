package restAssured2026;

import org.junit.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import junit.framework.Assert;

public class Aurthorization {
	public void BasicAuth()
	{
	    RequestSpecification requestSpec = RestAssured.given();
	    requestSpec.baseUri("http://postman-echo.com");
	    requestSpec.basePath("/basic-auth");

	    Response response = requestSpec.auth().preemptive().basic("postman", "password").get();
	    System.out.println("Response status: " + response.statusLine());
	    System.out.println("Response body: " + response.body().asString());
	    System.out.println("======================================");
	}

	@Test
	public void DigestAuth()
	{
	    // https://httpbin.org/basic-auth/raghu/raghu123
	    RequestSpecification requestSpec = RestAssured.given();

	    // Specify URL
	    requestSpec.baseUri("https://httpbin.org");
	    requestSpec.basePath("/basic-auth/raghu/raghu123");

	    // perform get request
	    // Response response = requestSpec.get();
	    Response response = requestSpec.auth().digest("raghu", "raghu123").get();
	    Assert.assertEquals(response.statusCode()/*actual*/, 200);

	    // print status line
	    System.out.println("Digest Auth Response status: " + response.statusLine());
	    System.out.println("Digest Auth Response body: " + response.body().asString());
	    System.out.println("======================================");
	}

}