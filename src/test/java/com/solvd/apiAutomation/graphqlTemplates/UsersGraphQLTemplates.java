package com.solvd.apiAutomation.graphqlTemplates;

public class UsersGraphQLTemplates {

    public static String getUsersList() {
        return """
                    query {
                      users {
                        nodes {
                          id
                          name
                          email
                        }
                      }
                    }
                """;
    }

    public static String getUserById() {
        return """
                    query ($id: ID!) {
                      user(id: $id) {
                        id
                        name
                        email
                        status
                      }
                    }
                """;
    }

    public static String createUser() {
        return """
                    mutation ($name: String!, $email: String!, $gender: String!, $status: String!) {
                      createUser(input: {
                        name: $name
                        email: $email
                        gender: $gender
                        status: $status
                      }) {
                        user {
                          id
                          name
                          email
                        }
                      }
                    }
                """;
    }

    public static String updateUser() {
        return """
                    mutation ($id: Int!, $status: String!) {
                      updateUser(input: {
                        id: $id
                        status: $status
                      }) {
                        user {
                          id
                          name
                          email
                          status
                        }
                      }
                    }
                """;
    }

    public static String deleteUser() {
        return """
                    mutation ($id: Int!) {
                      deleteUser(input: { id: $id }) {
                        user {
                          id
                        }
                      }
                    }
                """;
    }
}