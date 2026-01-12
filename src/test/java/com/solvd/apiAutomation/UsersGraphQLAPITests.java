package com.solvd.apiAutomation;

import com.solvd.apiAutomation.api.UsersGraphQLAPI;
import com.solvd.apiAutomation.graphqlTemplates.UsersGraphQLTemplates;
import com.solvd.apiAutomation.utils.ConfigReader;
import com.solvd.apiAutomation.utils.ResponseValidator;
import com.solvd.apiAutomation.utils.UserFactory;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

import java.util.List;
import java.util.Map;

public class UsersGraphQLAPITests {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = ConfigReader.getBaseUrl();
    }

    @Test
    public void getAllUsersTest() {
        Response response = UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.getUsersList(),
                Map.of()
        );

        List<?> users = response.jsonPath().getList("data.users.nodes");
        assertFalse(users.isEmpty(), "User list is empty");
    }

    @Test
    public void getUserTest() {
        Map<String, Object> user = UserFactory.getRandomUser();

        Response createResponse = UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.createUser(),
                user
        );

        int userId = createResponse.jsonPath()
                .getInt("data.createUser.user.id");

        Response getResponse = UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.getUserById(),
                Map.of("id", userId)
        );

        assertEquals(getResponse.jsonPath().getInt("data.user.id"), userId);
        ResponseValidator.validateGraphQLBody(getResponse, user, "data.user");

        UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.deleteUser(),
                Map.of("id", userId)
        );
    }

    @Test
    public void addUserTest() {
        Map<String, Object> user = UserFactory.getRandomUser();

        Response response = UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.createUser(),
                user
        );

        ResponseValidator.validateGraphQLBody(response, user, "data.createUser.user");

        UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.deleteUser(),
                Map.of("id", response.jsonPath()
                        .getInt("data.createUser.user.id"))
        );
    }

    @Test
    public void updateUserTest() {
        Map<String, Object> user = UserFactory.getRandomUser();

        int userId = UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.createUser(),
                user
        ).jsonPath().getInt("data.createUser.user.id");

        Response response = UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.updateUser(),
                Map.of(
                        "id", userId,
                        "status", "inactive"
                )
        );

        assertEquals(response.jsonPath().getString("data.updateUser.user.status"), "inactive");
        ResponseValidator.validateGraphQLBody(response, user, "data.updateUser.user");

        UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.deleteUser(),
                Map.of("id", userId)
        );
    }

    @Test
    public void deleteUserTest() {
        Map<String, Object> user = UserFactory.getRandomUser();

        int userId = UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.createUser(),
                user
        ).jsonPath().getInt("data.createUser.user.id");

        Response deleteResponse = UsersGraphQLAPI.executeQuery(
                UsersGraphQLTemplates.deleteUser(),
                Map.of("id", userId)
        );

        assertEquals(deleteResponse.jsonPath().getInt("data.deleteUser.user.id"), userId);
    }
}