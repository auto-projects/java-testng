package api.specifications;

import api.config.ApiConfig;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecFactory {

    private RequestSpecFactory() {
    }

    public static RequestSpecification getDefaultRequestSpec() {

        RequestSpecBuilder builder = new RequestSpecBuilder();

        builder.setBaseUri(ApiConfig.getBaseUrl());
        builder.setContentType(ContentType.JSON);
        builder.setAccept(ContentType.JSON);

        String token = ApiConfig.getToken();

        if (!token.isBlank()) {
            builder.addHeader("Authorization", "Bearer " + token);
        }

        return builder.build();
    }
}