package com.e2e.empmgmnt.tests;

import com.e2e.empmgmnt.apis.endpoints.EmployeeEndpoints;
import com.e2e.empmgmnt.apis.pojo.Employee;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Map;

import static com.e2e.empmgmnt.apis.filters.RequestResponseLoggingFilter.log;

public class EmployeeTest {

    Employee employee;
    Faker faker;
    Response response;
    int id;
    Map<String, String> headers;

    @BeforeClass
    public void setUp() {
        faker = new Faker();
        employee = new Employee();
        employee.setName(faker.name().fullName());
        employee.setEmail(faker.internet().emailAddress());
        employee.setDepartment(faker.commerce().department());
        employee.setSalary(faker.number().numberBetween(100, 10000));
    }

    @Test
    public void postEmployeeTest() {
        response = EmployeeEndpoints.createEmployee(employee);
        Assert.assertEquals(response.statusCode(), 201);
        id = response.jsonPath().getInt("id");
        log.info("employee id : {}", id);

    }


    @Test(dependsOnMethods = {"postEmployeeTest"})
    public void getEmployeeTest() {
        response = EmployeeEndpoints.getEmployee(id);
        Assert.assertEquals(response.statusCode(), 200);

    }

    @Test(dependsOnMethods = {"getEmployeeTest"})
    public void putEmployeeTest() {
        // updating employee department and salary
        employee.setName(faker.name().fullName());
        employee.setEmail(faker.internet().emailAddress());
        employee.setDepartment(faker.commerce().department());
        employee.setSalary(faker.number().numberBetween(100, 10000));

        response = EmployeeEndpoints.updateEmployee(employee, id);
        Assert.assertEquals(response.statusCode(), 200);

    }

    @Test(dependsOnMethods = {"putEmployeeTest"})
    public void patchEmployeeTest() {
        // updating department
        employee.setDepartment(faker.commerce().department());
        response = EmployeeEndpoints.patchEmployee(employee, id);
        Assert.assertEquals(response.statusCode(), 200);

    }

    @Test(dependsOnMethods = {"patchEmployeeTest"})
    public void deleteEmployeeTest() {
        response = EmployeeEndpoints.deleteEmployee(id);
        Assert.assertEquals(response.statusCode(), 204);

    }

    @Test
    public void getAllEmployees() {
        response = EmployeeEndpoints.getAllEmployees();
        Assert.assertEquals(response.statusCode(), 200);

    }
}
