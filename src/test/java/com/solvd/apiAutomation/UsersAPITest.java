package com.solvd.apiAutomation;

import com.solvd.apiAutomation.api.UsersAPI;
import com.solvd.apiAutomation.utils.ConfigReader;
import com.solvd.apiAutomation.utils.ResponseValidator;
import com.solvd.apiAutomation.utils.UserFactory;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UsersAPITest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = ConfigReader.getBaseUrl();
    }

    @Test
    public void addUserTest() {
        Map<String, Object> user = UserFactory.getRandomUser();
        Response response = UsersAPI.addUser(user);

        ResponseValidator.validateJsonStatusCode(response.getStatusCode(), 201);
        ResponseValidator.validateJsonHeader(response);
        ResponseValidator.validateJsonBody(response, user);

        UsersAPI.deleteUser(response.jsonPath().getInt("id"));
    }

    @Test
    public void getUserTest() {
        Map<String, Object> user = UserFactory.getRandomUser();
        Response response = UsersAPI.addUser(user);
        int userId = response.jsonPath().getInt("id");

        Response getResponse = UsersAPI.getUser(userId);

        assertEquals(getResponse.jsonPath().getInt("id"), userId);
        ResponseValidator.validateJsonStatusCode(getResponse.getStatusCode(), 200);
        ResponseValidator.validateJsonHeader(response);
        ResponseValidator.validateJsonBody(response, user);

        UsersAPI.deleteUser(userId);
    }

    @Test
    public void getAllUsersTest() {
        Response response = UsersAPI.getAllUsers();

        ResponseValidator.validateJsonStatusCode(response.getStatusCode(), 200);
        List<?> users = response.jsonPath().getList("$");
        assertFalse(users.isEmpty(), "User list is empty");
    }

    @Test
    public void updateUserWithPutTest() {
        Map<String, Object> user = UserFactory.getRandomUser();
        int userId = UsersAPI.addUser(user)
                .jsonPath().getInt("id");

        Map<String, Object> updatedUser = UserFactory.getRandomUser();
        Response response = UsersAPI.updateUserPut(updatedUser, userId);

        assertEquals(response.jsonPath().getInt("id"), userId);
        ResponseValidator.validateJsonStatusCode(response.getStatusCode(), 200);
        ResponseValidator.validateJsonHeader(response);
        ResponseValidator.validateJsonBody(response, updatedUser);

        UsersAPI.deleteUser(userId);
    }

    @Test
    public void updateUserStatusWithPatchTest() {
        Map<String, Object> user = UserFactory.getRandomUser();
        int userId = UsersAPI.addUser(user)
                .jsonPath().getInt("id");

        Map<String, Object> patchBody = new HashMap<>();
        patchBody.put("status", "inactive");

        Response response = UsersAPI.updateUserPatch(patchBody, userId);

        assertEquals(response.jsonPath().getString("status"), patchBody.get("status"));
        ResponseValidator.validateJsonStatusCode(response.getStatusCode(), 200);
        ResponseValidator.validateJsonHeader(response);
        ResponseValidator.validateJsonBody(response, user);

        UsersAPI.deleteUser(userId);
    }

    @Test
    public void deleteUserTest() {
        Map<String, Object> user = UserFactory.getRandomUser();
        int userId = UsersAPI.addUser(user)
                .jsonPath().getInt("id");

        Response response = UsersAPI.deleteUser(userId);

        ResponseValidator.validateJsonStatusCode(response.getStatusCode(), 204);
        assertTrue(response.getBody().asString().isEmpty());
    }

    @Test
    public void getDeletedUserTest() {
        Map<String, Object> user = UserFactory.getRandomUser();
        int userId = UsersAPI.addUser(user)
                .jsonPath().getInt("id");

        UsersAPI.deleteUser(userId);
        Response response = UsersAPI.getUser(userId);
        ResponseValidator.validateJsonStatusCode(response.getStatusCode(), 404);
    }

    @Test
    public void createUserWithInvalidEmailTest() {
        Map<String, Object> user = UserFactory.getRandomUser();
        user.put("email", "invalid-email");

        Response response = UsersAPI.addUser(user);
        ResponseValidator.validateJsonStatusCode(response.getStatusCode(), 422);

        assertTrue(response.asString().contains("email"));
    }

    @Test
    public void updateNonExistingUserTest() {
        Map<String, Object> body = new HashMap<>();
        body.put("name", "Ghost");

        Response response = UsersAPI.updateUserPut(body, -1);

        ResponseValidator.validateJsonStatusCode(response.getStatusCode(), 404);
    }

    @Test
    public void deleteNonExistingUserTest() {
        Response response = UsersAPI.deleteUser(-1);

        ResponseValidator.validateJsonStatusCode(response.getStatusCode(), 404);
    }
}