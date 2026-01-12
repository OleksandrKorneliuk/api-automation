package com.solvd.apiAutomation.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

public class UsersAPI {

    private static final String USERS_ENDPOINT = "/users";
    private static final String TOKEN = System.getenv("GOREST_TOKEN");

    public static Response addUser(Map<String, Object> requestBody) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + TOKEN)
                .body(requestBody)
                .basePath(USERS_ENDPOINT)
                .when()
                .post();
    }

    public static Response getUser(int userId) {
        return RestAssured
                .given()
                .header("Authorization", "Bearer " + TOKEN)
                .basePath(USERS_ENDPOINT)
                .when()
                .get("/" + userId);
    }

    public static Response getAllUsers() {
        return RestAssured
                .given()
                .header("Authorization", "Bearer " + TOKEN)
                .basePath(USERS_ENDPOINT)
                .when()
                .get();
    }

    public static Response updateUserPut(Map<String, Object> requestBody, int userId) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + TOKEN)
                .body(requestBody)
                .basePath(USERS_ENDPOINT)
                .when()
                .put("/" + userId);
    }

    public static Response updateUserPatch(Map<String, Object> requestBody, int userId) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + TOKEN)
                .body(requestBody)
                .basePath(USERS_ENDPOINT)
                .when()
                .patch("/" + userId);
    }

    public static Response deleteUser(int userId) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + TOKEN)
                .basePath(USERS_ENDPOINT)
                .when()
                .delete("/" + userId);
    }
}