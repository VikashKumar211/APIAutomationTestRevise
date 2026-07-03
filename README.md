# 🚀 API Test Automation Framework

A robust and scalable API Test Automation Framework built using **Java**, **Rest Assured**, **TestNG**, and **Allure Reports**. This project demonstrates end-to-end API testing by automating various HTTP methods, validating responses, and generating detailed execution reports.

---

## 📌 Tech Stack

- Java 17+
- Maven
- Rest Assured
- TestNG
- Allure Reports
- Jackson/Gson (JSON Parsing)
- Log4j2 (Logging)
- Extent/Allure Reporting
- IntelliJ IDEA
- Git & GitHub

---

## 📂 Project Structure

```
API-Test-Automation
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── base
│   │   │   ├── config
│   │   │   ├── endpoints
│   │   │   ├── payloads
│   │   │   ├── utilities
│   │   │   └── listeners
│   │
│   └── test
│       ├── java
│       │   ├── tests
│       │   ├── assertions
│       │   └── dataProviders
│       └── resources
│           ├── testdata
│           └── config.properties
│
├── allure-results
├── test-output
├── pom.xml
└── README.md
```

---

# ✨ Features

- API Automation using Rest Assured
- TestNG Framework
- Maven Build Management
- Allure Reporting
- Request & Response Logging
- JSON Schema Validation
- Response Validation
- Status Code Validation
- Header Validation
- Authentication Support
- Data Driven Testing
- Reusable Utilities
- Cross Environment Support
- Easy Maintenance

---

# 🌐 HTTP Methods Covered

This framework automates testing for the following HTTP methods:

| Method | Purpose |
|---------|----------|
| ✅ GET | Retrieve Resources |
| ✅ POST | Create Resources |
| ✅ PUT | Update Complete Resource |
| ✅ PATCH | Partial Resource Update |
| ✅ DELETE | Delete Resource |
| ✅ HEAD | Retrieve Headers Only |
| ✅ OPTIONS | Supported Operations |
| ✅ TRACE | Request Diagnostics *(if supported)* |

---

# ✅ Validations Performed

- Status Code Validation
- Response Time Validation
- Response Body Validation
- Header Validation
- Content-Type Validation
- JSON Schema Validation
- Authentication Validation
- Error Response Validation

---

# 🔐 Authentication Supported

- Basic Authentication
- Bearer Token
- OAuth 2.0
- API Key
- JWT Authentication

---

# 📊 Reporting

This framework uses **Allure Reports** for rich and interactive test reporting.

Features include:

- Test Summary
- Passed / Failed / Skipped Tests
- Execution Timeline
- Detailed Logs
- Attachments
- Error Screenshots (if applicable)
- Environment Information

---

# ▶️ Running the Tests

Run all tests

```bash
mvn clean test
```

Run a TestNG Suite

```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

Generate Allure Results

```bash
allure serve allure-results
```

Or

```bash
allure generate allure-results --clean
```

---

# 📦 Maven Dependencies

Major dependencies used:

- Rest Assured
- TestNG
- Allure TestNG
- Jackson
- Gson
- Log4j2
- Apache Commons
- JSON Schema Validator

---

# 📁 Test Scenarios

This framework covers:

- Positive Test Cases
- Negative Test Cases
- Boundary Testing
- Invalid Payload Validation
- Missing Parameter Validation
- Authentication Failure
- Authorization Failure
- CRUD Operations
- Data Driven Testing
- Response Schema Validation

---

# 📈 Future Enhancements

- Jenkins CI/CD Integration
- GitHub Actions Pipeline
- Docker Support
- Parallel Execution
- Retry Mechanism
- Slack Notifications
- Email Reports
- Database Validation
- Performance Testing Integration
- Contract Testing
- API Mocking
- Environment Profiles

---

# 📚 Best Practices Followed

- Page Object Style API Design
- Reusable Request Specifications
- Utility Classes
- Clean Code Principles
- Configurable Environment
- Proper Exception Handling
- Modular Framework Design
- Logging and Reporting
- Data-Driven Testing
- Version Control with Git

---

# 👨‍💻 Author

**Vikash Kumar**

QA Automation Engineer

### Skills

- API Testing
- Rest Assured
- TestNG
- Java
- SQL
- Postman
- Selenium
- Maven
- Git & GitHub
- Jenkins
- Allure Reports
- Agile Methodology

---

## ⭐ If you find this project useful, don't forget to Star the repository!