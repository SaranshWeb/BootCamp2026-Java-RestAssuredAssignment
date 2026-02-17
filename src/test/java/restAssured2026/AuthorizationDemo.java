package restAssured2026;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationDemo {

    @SuppressWarnings("unchecked")
    @Test
    public void BearerToken() {

        RequestSpecification requestSpec = RestAssured.given();

        requestSpec.baseUri("https://gorest.co.in");
        requestSpec.basePath("/public/v2/users");

        JSONObject payload = new JSONObject();
        payload.put("name", "raghavendra");
        payload.put("gender", "Female");
        payload.put("email", "raghavendra@gmail.com");
        payload.put("status", "Active");

        String AuthToken = "Bearer 8b494ad1fe6e3ad4dbc0af119ab7c5d8086b2c6f13298718e32b098310efac2f";

        requestSpec.headers("Authorization", AuthToken);
        requestSpec.contentType("application/json");
        requestSpec.body(payload.toString());

        Response response = requestSpec.post();  // perform POST request

        Assert.assertEquals(response.statusCode(), 201, "check for status code");

        System.out.println("Response status line: " + response.statusLine());
        System.out.println("Response body: " + response.body().asString());
    }


    @Test
    public void GetWeatherDataByCity() {

        // create request specification
        RequestSpecification requestSpec = RestAssured.given();

        requestSpec.baseUri("https://api.openweathermap.org");

        requestSpec.basePath("/geo/1.0/direct?q={city name},&appid={API key}");

        requestSpec.queryParam("city name", "Delhi")
                   .queryParam("appid", "3e44cb6c678f31e83444db962eea40f7");

        Response response = requestSpec.get();

        System.out.println("Response status line: " + response.statusLine());
        System.out.println("Response body: " + response.body().asString());
    }
}