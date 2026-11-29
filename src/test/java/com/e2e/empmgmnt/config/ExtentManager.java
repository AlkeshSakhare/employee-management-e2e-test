package com.e2e.empmgmnt.config;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExtentManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getInstance() {

        if (extent == null) {
            try {
                Files.createDirectories(Path.of("target/extent-reports"));

            } catch (IOException e) {
                throw new RuntimeException("Unable to create report directory", e);
            }

            ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-reports/ExtentReport.html");

            spark.config().setDocumentTitle("Employee API Automation Report");
            spark.config().setReportName("Employee Management API Tests");
            spark.config().setTheme(Theme.STANDARD);
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Framework", "Rest Assured + TestNG");

            // Java Information
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            // Operating System Information
            extent.setSystemInfo("OS Name", System.getProperty("os.name"));
            // User and System Information
            extent.setSystemInfo("User Name", System.getProperty("user.name"));
            extent.setSystemInfo("Environment", "QA");
        }

        return extent;
    }
}
