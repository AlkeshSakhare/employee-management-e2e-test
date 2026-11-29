package com.e2e.empmgmnt.apis.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RequestResponseLoggingFilter implements Filter {

    public static final Logger log =
            LoggerFactory.getLogger(RequestResponseLoggingFilter.class);

    @Override
    public Response filter(
            FilterableRequestSpecification requestSpec,
            FilterableResponseSpecification responseSpec,
            FilterContext context) {

        long startTime = System.currentTimeMillis();

        log.info("========== API REQUEST ==========");
        log.info("Method     : {}", requestSpec.getMethod());
        log.info("URI        : {}", requestSpec.getURI());
        log.info("Headers    : {}", requestSpec.getHeaders());
        log.info("Request Body:\n {}", (Object) requestSpec.getBody());

        try {

            Response response = context.next(requestSpec, responseSpec);

            long responseTime = System.currentTimeMillis() - startTime;

            log.info("========== API RESPONSE ==========");
            log.info("Status Code : {}", response.getStatusCode());
            log.info("Status Line : {}", response.getStatusLine());
            log.info("Response Time: {} ms", responseTime);
            log.info("Headers     : {}", response.getHeaders());
            log.info("Response Body:\n{}",
                    response.getBody().asPrettyString());

            log.info("==================================");

            return response;

        } catch (Exception e) {

            log.error("API execution failed: {}", e.getMessage(), e);
            throw e;
        }
    }
}
