package com.e2e.empmgmnt.apis.endpoints;

import com.e2e.empmgmnt.apis.pojo.Employee;
import com.e2e.empmgmnt.apis.routes.Routes;
import com.e2e.empmgmnt.config.ApiConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class EmployeeEndpoints {


    public static Response getAllEmployees() {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .when()
                .get(Routes.get_employees)
                .thenReturn();
    }


    public static Response getEmployee(int empid) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .pathParam("employee", empid)
                .when()
                .get(Routes.get_employee)
                .thenReturn();
    }

    public static Response createEmployee(Employee employee) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .contentType(ContentType.JSON)
                .when()
                .body(employee)
                .post(Routes.post_employee)
                .thenReturn();
    }

    public static Response updateEmployee(Employee employee, int empid) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .pathParam("employee", empid)
                .contentType(ContentType.JSON)
                .when()
                .body(employee)
                .put(Routes.put_employee)
                .thenReturn();
    }

    public static Response patchEmployee(Employee employee, int empid) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .pathParam("employee", empid)
                .contentType(ContentType.JSON)
                .when()
                .body(employee)
                .patch(Routes.patch_employee)
                .thenReturn();
    }

    public static Response deleteEmployee(int empid) {
        return given()
                .spec(ApiConfig.getRequestSpec())
                .pathParam("employee", empid)
                .when()
                .delete(Routes.delete_employee)
                .thenReturn();
    }
}
