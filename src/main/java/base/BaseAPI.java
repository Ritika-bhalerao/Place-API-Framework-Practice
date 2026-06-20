package base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import managers.RequestSpecManager;


import static io.restassured.RestAssured.given;

public class BaseAPI {

    protected Response post(String endpoint, Object body) {

        return given()
                .spec(RequestSpecManager.getRequestSpec())
                .body(body)
                .when()
                .post(endpoint);
//        return given()
//                .log().all()
//                .spec(RequestSpecManager.getRequestSpec())
//                .body(body)
//                .when()
//                .post(endpoint)
//                .then()
//                .extract()
//                .response();
   }

    protected Response get(String endpoint) {

        return given()
                .spec(RequestSpecManager.getRequestSpec())
                .get(endpoint);
    }

    protected Response put(String endpoint, Object body) {

        return given()
                .spec(RequestSpecManager.getRequestSpec())
                .body(body)
                .put(endpoint);
    }

    protected Response delete(String endpoint) {

        return given()
                .spec(RequestSpecManager.getRequestSpec())
                .delete(endpoint);
    }
}

/*
Purpose:
Common RequestSpecification
Base URI
Logging
Authentication
Headers
 */
