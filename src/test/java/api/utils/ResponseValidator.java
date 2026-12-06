package api.utils;

import io.restassured.response.Response;
import org.testng.Assert;

public final class ResponseValidator {

    private ResponseValidator() {
    }

    public static void validateStatusCode(
            Response response, int expectedStatusCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                expectedStatusCode,
                "Unexpected HTTP status code"
        );
    }

    public static void validateJsonContentType(Response response) {

        Assert.assertTrue(
                response.getContentType().contains("application/json"),
                "Expected JSON content type"
        );
    }

    public static void validateResponseNotEmpty(Response response) {

        Assert.assertFalse(
                response.getBody().asString().isBlank(),
                "Response body should not be empty"
        );
    }
}