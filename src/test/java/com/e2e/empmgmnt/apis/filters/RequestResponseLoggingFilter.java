package com.e2e.empmgmnt.apis.filters;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.e2e.empmgmnt.reports.ExtentTestManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RequestResponseLoggingFilter implements Filter {

    public static final Logger log = LoggerFactory.getLogger(RequestResponseLoggingFilter.class);

    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public Response filter(
            FilterableRequestSpecification requestSpec,
            FilterableResponseSpecification responseSpec,
            FilterContext context) {

        ExtentTest test = ExtentTestManager.getTest();

        long startTime = System.currentTimeMillis();

        // Request details
        String method = requestSpec.getMethod();
        String uri = requestSpec.getURI();
        String headers = requestSpec.getHeaders().toString();

        String requestBody = formatBody(requestSpec.getBody());

        log.info("========== REQUEST ==========");
        log.info("Method: {}", method);
        log.info("URI: {}", uri);
        log.info("Headers: {}", headers);
        log.info("Body: {}", requestBody);

        if (test != null) {

            String requestDetails =
                    "========== API REQUEST ==========\n" +
                            "Method  : " + method + "\n" +
                            "URI     : " + uri + "\n" +
                            "Headers :\n" + headers + "\n" +
                            "Body    :\n" + requestBody;

            test.info(MarkupHelper.createCodeBlock(requestDetails));

            //    test.info(MarkupHelper.createCodeBlock("REQUEST HEADERS:\n" + headers));

            if (!requestBody.isBlank()) {
                //      test.info(MarkupHelper.createCodeBlock("REQUEST BODY:\n" + requestBody));
            }
        }

        try {

            Response response = context.next(requestSpec, responseSpec);

            long responseTime = System.currentTimeMillis() - startTime;

            String responseHeaders = response.getHeaders().toString();

            String responseBody = response.getBody().asPrettyString();

            log.info("========== RESPONSE ==========");
            log.info("Status Code: {}", response.getStatusCode());
            log.info("Response Time: {} ms", responseTime);
            log.info("Headers: {}", responseHeaders);
            log.info("Body: {}", responseBody);

            if (test != null) {

                String responseDetails =
                        "========== API RESPONSE ==========\n" +
                                "Status Code   : " + response.getStatusCode() + "\n" +
                                "Response Time : " + responseTime + " ms\n" +
                                "Headers       :\n" + responseHeaders + "\n" +
                                "Body          :\n" + responseBody;

                test.info(MarkupHelper.createCodeBlock(responseDetails));
            }

            return response;

        } catch (Exception e) {

            if (test != null) {
                test.fail("API execution failed: " + e.getMessage());
            }

            log.error("API execution failed", e);

            throw e;
        }
    }

    private String formatBody(Object body) {

        if (body == null) {
            return "";
        }

        try {
            if (body instanceof String) {
                return mapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(
                                mapper.readTree((String) body)
                        );
            }

            return mapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(body);

        } catch (Exception e) {
            return String.valueOf(body);
        }
    }
}
