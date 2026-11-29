# API Automation Framework

## Overview

This project is a Java-based REST API Automation Framework developed using RestAssured, TestNG, Maven, and ExtentReports.

The framework is designed to automate REST API testing with reusable methods, structured logging, detailed test execution reports, and request/response validation.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Maven | Build Management |
| RestAssured | REST API Automation |
| TestNG | Test Execution Framework |
| ExtentReports | HTML Test Reports |
| JSON | Request/Response Handling |
| Log4j / Java Logging | Execution Logs |
| Git & GitHub | Version Control |

## Features

- REST API automation using RestAssured.
- Test execution using TestNG.
- Maven-based project management.
- Reusable API request methods.
- GET, POST, PUT, PATCH, and DELETE request support.
- JSON request and response validation.
- JSON response key extraction.
- HTTP status code validation.
- Request and response logging.
- Execution logs available in both console and log files.
- Extent HTML test reports.
- Request and response details captured in ExtentReports.
- Java version, operating system, and system information logging.
- Centralized test configuration and reusable utilities.

## Prerequisites

Make sure the following software is installed:

- Java JDK 17 or above
- Apache Maven
- Visual Studio Code / IntelliJ IDEA / Eclipse
- Git

Verify Java and Maven installations:

```bash
java -version
mvn -version
```

## Project Structure

```text
API-Automation-Framework
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.qa
│   │           ├── base
│   │           ├── utils
│   │           └── config
│   │
│   └── test
│       ├── java
│       │   └── com.qa
│       │       ├── tests
│       │       └── listeners
│       │
│       └── resources
│           └── testng.xml
│
├── logs
│
├── test-output
│
├── reports
│   └── ExtentReport.html
│
├── pom.xml
├── .gitignore
└── README.md
```

*Note: Adjust the package and folder names according to the actual project structure.*

## Installation

**1. Clone the repository**

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

**2. Navigate to the project directory**

```bash
cd API-Automation-Framework
```

**3. Install dependencies**

```bash
mvn clean install
```

## Execution

**Run all test cases:**

```bash
mvn clean test
```

**Run using TestNG XML:**

```bash
mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml
```

## Reports

After test execution, the framework generates an Extent HTML report containing:

- Test case execution status.
- Passed, failed, and skipped test cases.
- API request details.
- API response details.
- Request and response body.
- Execution logs and failure details.

Open the generated HTML report in a browser to view the execution results.

## Execution Logs

The framework maintains execution logs in:

- Console output.
- Log files inside the `logs` directory.

Logs include application information, test execution details, API request information, API response information, and execution errors.

## Git Configuration

The following generated and IDE-specific files should not be committed:

- `target/`
- `.idea/`
- `*.iml`
- `logs/`
- Generated test reports (if not intentionally version-controlled)

Refer to `.gitignore` for excluded files and directories.

## Future Enhancements

- Data-driven API testing.
- Environment-based configuration.
- API authentication and authorization.
- Schema validation.
- Database validation.
- CI/CD integration using Jenkins or GitHub Actions.
- Parallel test execution.

## Author

Java API Automation Framework

**Technologies:** Java | RestAssured | TestNG | Maven | ExtentReports
