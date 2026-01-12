package com.solvd.apiAutomation.utils;

import io.restassured.response.Response;

import java.util.Map;

import static org.testng.Assert.*;

public class ResponseValidator {

    public static void validateJsonStatusCode(int actualStatus, int expectedStatus) {
        assertEquals(actualStatus, expectedStatus, "Unexpected status code");
    }

    public static void validateJsonHeader(Response response) {
        assertTrue(response.getHeader("Content-Type").contains("application/json"));
        assertNotNull(response.getHeader("Cache-Control"));
    }

    public static void validateJsonBody(Response response, Map<String, Object> expectedUserData) {
        assertEquals(response.jsonPath().getString("name"), expectedUserData.get("name"));
        assertEquals(response.jsonPath().getString("email"), expectedUserData.get("email"));
    }

    public static void validateGraphQLBody(Response response, Map<String, Object> expectedUserData, String basePath) {
        assertEquals(
                response.jsonPath().getString(basePath + ".name"),
                expectedUserData.get("name")
        );
        assertEquals(
                response.jsonPath().getString(basePath + ".email"),
                expectedUserData.get("email")
        );
    }
}
