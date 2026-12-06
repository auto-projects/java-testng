package api.base;

import api.clients.UserApiClient;
import api.specifications.RequestSpecFactory;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

import org.testng.annotations.BeforeClass;

public class BaseApiTest {

    protected RequestSpecification requestSpec;

    protected UserApiClient userApiClient;

    @BeforeClass(alwaysRun = true)
    public void setup() {

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        requestSpec =
                RequestSpecFactory.getDefaultRequestSpec();

        userApiClient =
                new UserApiClient(requestSpec);
    }
}