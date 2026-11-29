package com.e2e.empmgmnt.config;

import com.e2e.empmgmnt.apis.filters.RequestResponseLoggingFilter;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ApiConfig {
    static Map<String, String> headers = new HashMap<>();
    private static RequestSpecification requestSpec;

    public static Map<String, String> getHeaders() {
        headers.put("X-UUID", UUID.randomUUID().toString());
        // headers.put("Content-Type", "application/json");
        return headers;
    }

    public static RequestSpecification getRequestSpec() {

        if (requestSpec == null) {

            requestSpec = new RequestSpecBuilder()
                    .setBaseUri("http://localhost:8080")
                    .addHeaders(getHeaders())
                    .addFilter(new RequestResponseLoggingFilter())
                    .build();
        }

        return requestSpec;
    }
}
