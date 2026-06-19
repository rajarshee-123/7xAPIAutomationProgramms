package org.example.ex_19062026.CRUD.POST;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class NonBDDStylePOST {
    public static void main(String[] args) {
        System.out.println("BDD Style POST Test CREATE TOKEN");

        //Payload - String(1%), HashMap(4%), Classes (97%)

  String Payload =   "{\n" +
            "    \"username\" : \"admin\",\n" +
            "    \"password\" : \"password123\"\n" +
            "}";

  //Given - RequestSpecification
        RequestSpecification r = RestAssured.given();
               r.baseUri("https://restful-booker.herokuapp.com");
               r.basePath("/auth").log().all();
                r.contentType("application/json");
                r.body(Payload);

             //When - Response
        Response response = r.when().post();

        //Then - ValidatableResponse
        ValidatableResponse validatableResponse = response.then();
                validatableResponse.log().all().statusCode(200);
    }
}
