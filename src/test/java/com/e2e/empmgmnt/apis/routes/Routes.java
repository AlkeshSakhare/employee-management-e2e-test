package com.e2e.empmgmnt.apis.routes;

public class Routes {
    public static String baseURL = "http://localhost:8080/api";
    public static String post_employee = baseURL + "/employees";
    public static String get_employees = baseURL + "/employees";
    public static String get_employee = baseURL + "/employees/{employee}";
    public static String put_employee = baseURL + "/employees/{employee}";
    public static String patch_employee = baseURL + "/employees/{employee}";
    public static String delete_employee = baseURL + "/employees/{employee}";
}
