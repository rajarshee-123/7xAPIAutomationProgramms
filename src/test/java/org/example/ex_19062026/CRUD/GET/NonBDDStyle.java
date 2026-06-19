package org.example.ex_19062026.CRUD.GET;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class NonBDDStyle {
    static RequestSpecification r;

    public static void main(String[] args) {
        r = RestAssured.given();
        r.baseUri("https://zippopotam.us");
        System.out.println("Non BDD Style GET Test");
        testnonBDD_1();
        testnonBDD_2();
    }

    private static void testnonBDD_2() {
        r.basePath("/IN/-1");
        r.when().get();
        r.then().log().all().statusCode(200);
    }

    public static void testnonBDD_1(){
        r.basePath("/IN/700063");
        r.when().get();
        r.then().log().all().statusCode(200);
    }


    }

