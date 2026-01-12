package com.solvd.apiAutomation.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

public class UsersGraphQLAPI {

    private static final String GRAPHQL_ENDPOINT = "/graphql";
    private static final String TOKEN = System.getenv("GOREST_TOKEN");

    public static Response executeQuery(String query, Map<String, Object> variables) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + TOKEN)
                .body(Map.of(
                        "query", query,
                        "variables", variables
                ))
                .post(GRAPHQL_ENDPOINT);
    }
}