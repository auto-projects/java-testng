package api.tests;

import api.base.BaseApiTest;
import api.utils.ResponseValidator;
import api.specifications.ResponseSpecFactory;

import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.*;

public class UserApiTest extends BaseApiTest {

    private String loadUserTestData() {

        try (InputStream input =
                     getClass().getClassLoader()
                             .getResourceAsStream("testdata/user.json")) {

            if (input == null) {
                throw new IllegalStateException(
                        "Could not find testdata/user.json"
                );
            }

            return new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to load user test data", e
            );
        }
    }

    // =========================
    // GET TESTS
    // =========================

    @Test
    public void verifyGetAllUsers() {

        Response response = userApiClient.getAllUsers();

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateJsonContentType(response);
        ResponseValidator.validateResponseNotEmpty(response);

        response.then()
                .spec(ResponseSpecFactory.getJsonResponseSpec())
                .body("size()", greaterThan(0))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue())
                .body("[0].username", notNullValue())
                .body("[0].email", notNullValue());
    }

    @Test
    public void verifyGetUserById() {

        Response response = userApiClient.getUserById(1);

        ResponseValidator.validateStatusCode(response, 200);

        response.then()
                .spec(ResponseSpecFactory.getJsonResponseSpec())
                .body("id", equalTo(1))
                .body("name", equalTo("Leanne Graham"))
                .body("username", equalTo("Bret"))
                .body("email", equalTo("Sincere@april.biz"));
    }

    @Test
    public void verifyGetUserWithInvalidId() {

        Response response = userApiClient.getUserById(999);

        ResponseValidator.validateStatusCode(response, 404);
    }

    @Test
    public void verifyUserResponseDataTypes() {

        Response response = userApiClient.getUserById(1);

        ResponseValidator.validateStatusCode(response, 200);

        Assert.assertTrue(
                response.jsonPath().get("id") instanceof Integer
        );

        Assert.assertTrue(
                response.jsonPath().get("name") instanceof String
        );

        Assert.assertTrue(
                response.jsonPath().get("email") instanceof String
        );
    }

    // =========================
    // POST TESTS
    // =========================

    @Test
    public void verifyCreateUser() {

        String requestBody = loadUserTestData();

        Response response =
                userApiClient.createUser(requestBody);

        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateJsonContentType(response);

        response.then()
                .body("name", equalTo("John Doe"))
                .body("username", equalTo("johndoe"))
                .body("email", equalTo("john@example.com"))
                .body("id", notNullValue());
    }

    @Test
    public void verifyCreateUserWithDifferentData() {

        Map<String, Object> user = new HashMap<>();

        user.put("name", "Jane Smith");
        user.put("username", "janesmith");
        user.put("email", "jane@example.com");

        Response response = userApiClient.createUser(user);

        ResponseValidator.validateStatusCode(response, 201);

        response.then()
                .body("name", equalTo("Jane Smith"))
                .body("email", equalTo("jane@example.com"));
    }

    // =========================
    // PUT TESTS
    // =========================

    @Test
    public void verifyUpdateUser() {

        Map<String, Object> user = new HashMap<>();

        user.put("id", 1);
        user.put("name", "Updated User");
        user.put("username", "updateduser");
        user.put("email", "updated@example.com");

        Response response =
                userApiClient.updateUser(1, user);

        ResponseValidator.validateStatusCode(response, 200);

        response.then()
                .body("id", equalTo(1))
                .body("name", equalTo("Updated User"))
                .body("username", equalTo("updateduser"))
                .body("email", equalTo("updated@example.com"));
    }

    // =========================
    // PATCH TESTS
    // =========================

    @Test
    public void verifyPartialUpdateUser() {

        Map<String, Object> update = new HashMap<>();

        update.put("name", "Patched User");

        Response response =
                userApiClient.patchUser(1, update);

        ResponseValidator.validateStatusCode(response, 200);

        response.then()
                .body("id", equalTo(1))
                .body("name", equalTo("Patched User"));
    }

    // =========================
    // DELETE TESTS
    // =========================

    @Test
    public void verifyDeleteUser() {

        Response response = userApiClient.deleteUser(1);

        ResponseValidator.validateStatusCode(response, 200);
    }

    // =========================
    // HEADER TESTS
    // =========================

    @Test
    public void verifyResponseHeaders() {

        Response response = userApiClient.getUserById(1);

        ResponseValidator.validateStatusCode(response, 200);

        Assert.assertTrue(
                response.getHeader("Content-Type")
                        .contains("application/json"),
                "Content-Type header should be JSON"
        );
    }

    // =========================
    // RESPONSE STRUCTURE TESTS
    // =========================

    @Test
    public void verifyUserAddressDetails() {

        Response response = userApiClient.getUserById(1);

        ResponseValidator.validateStatusCode(response, 200);

        response.then()
                .body("address.street", notNullValue())
                .body("address.city", notNullValue())
                .body("address.zipcode", notNullValue())
                .body("company.name", notNullValue());
    }
}