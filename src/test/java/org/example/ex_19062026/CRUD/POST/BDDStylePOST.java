package org.example.ex_19062026.CRUD.POST;

import io.restassured.RestAssured;

public class BDDStylePOST {
    public static void main(String[] args) {
        System.out.println("BDD Style POST Test CREATE TOKEN");

        //Payload - String(1%), HashMap(4%), Classes (97%)

  String Payload =   "{\n" +
            "    \"username\" : \"admin\",\n" +
            "    \"password\" : \"password123\"\n" +
            "}";

        RestAssured
                .given().baseUri("https://restful-booker.herokuapp.com")
                .basePath("/auth").log().all()
                .contentType("application/json")
                .body(Payload)
                .when().post()
                .then().log().all().statusCode(200);
    }
}
