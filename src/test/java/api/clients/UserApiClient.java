package api.clients;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private final RequestSpecification requestSpec;

    public UserApiClient(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }

    public Response getAllUsers() {

        return given()
                .spec(requestSpec)
                .when()
                .get("/users");
    }

    public Response getUserById(int userId) {

        return given()
                .spec(requestSpec)
                .when()
                .get("/users/{id}", userId);
    }

    public Response createUser(Object requestBody) {

        return given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .post("/users");
    }

    public Response updateUser(int userId, Object requestBody) {

        return given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .put("/users/{id}", userId);
    }

    public Response patchUser(int userId, Object requestBody) {

        return given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .patch("/users/{id}", userId);
    }

    public Response deleteUser(int userId) {

        return given()
                .spec(requestSpec)
                .when()
                .delete("/users/{id}", userId);
    }
}