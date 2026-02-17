package restAssured2026;


import io.restassured.RestAssured;

import io.restassured.response.Response;

public class GetResponseDetails {

    public static void main(String[] args) {

       
        RestAssured.baseURI = "https://restful-booker.herokuapp.com/booking";
        Response response = RestAssured.given().when().get();
        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);
        
        System.out.println("Complete Response:");
        System.out.println(response.asString());
        
        System.out.println("Response Body:");
        System.out.println(response.getBody().asString());
        
        String statusLine = response.getStatusLine();
        System.out.println("Status Line: " + statusLine);
        
        String contentType = response.getContentType();
        System.out.println("Content Type: " + contentType);
        
        long responseTime = response.getTime();
        System.out.println("Response Time: " + responseTime + " ms");

    }

}
 