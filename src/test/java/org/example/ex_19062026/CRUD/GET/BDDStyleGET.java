package org.example.ex_19062026.CRUD.GET;

import io.restassured.RestAssured;

public class BDDStyleGET {

    public static void main(String[] args) {
        System.out.println("BDD Style GET Test");

        test1();
        test2();
    }

    public static void test1() {
        RestAssured
                .given().baseUri("https://zippopotam.us")
                .basePath("/IN/700063")
                .when().log().all().get()
                .then().log().all().statusCode(200);
    }

    public static void test2() {
        RestAssured
                .given().baseUri("https://zippopotam.us")
                .basePath("/IN/-1")
                .when().log().all().get()
                .then().log().all().statusCode(200);
    }
}
