# E-Commerce Automation Framework

E-Commerce Automation Framework is a Selenium Java Automation Project developed using Page Object Model (POM), TestNG, Maven, and Extent Reports.

The framework automates major functionalities of an E-Commerce website including authentication, product search, cart management, checkout flow, and form validations.

---

# Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Extent Reports
- Log4j2
- WebDriverManager

---

# Framework Features

- Page Object Model Design Pattern
- Reusable Base Classes
- Explicit Wait Synchronization
- JavaScript Executor Support
- Screenshot Capture on Failure
- Extent HTML Reporting
- Log4j2 Logging
- Retry Analyzer for Failed Tests
- Data Provider Support
- Maven Build Management
- Cross Browser Ready Framework

---

# Application Modules Automated

## Authentication Module

- User Login Validation
- Invalid Login Validation
- Logout Validation
- User Registration Validation

---

## Product Module

- Product Search Validation
- Product Details Validation
- Product Navigation Validation

---

## Cart Module

- Add Product to Cart
- Remove Product from Cart
- Cart Validation

---

## Checkout Module

- Complete Checkout Flow
- Checkout Without Login Validation

---

## Validation Module

- Empty Field Validation
- Invalid Email Validation

---

# Total Test Cases

 Module - Test Cases 
 Authentication - 4 
 Product - 3 
 Cart - 3 
 Checkout - 2 
 Validation - 2 
 Total - 14 

# Reports
Extent Reports are generated inside:
reports/

# Screenshots
Failed test screenshots are stored inside:
screenshots/

# Logs
Execution logs are stored inside:
logs/

# Retry Analyzer
Retry Analyzer is implemented to rerun failed test cases automatically during flaky execution scenarios.

# Framework Constants
FrameworkConstants.java centralizes reusable framework configurations such as:

Timeout values
File paths
Browser names
Report locations
Screenshot locations

# Running the Framework
Run Using Maven
    mvn clean test
Run Using TestNG
    testng.xml

# Maven Dependencies
selenium-java
testng
extentreports
log4j2
webdrivermanager
commons-io

# Key Framework Components
BaseTest
BasePage
DriverFactory
ConfigReader
ExtentManager
ScreenshotUtils
LoggerUtils
RetryAnalyzer

# Future Enhancements
Jenkins CI/CD Integration
Parallel Execution
Docker Support
Excel Data Driven Framework
Allure Reporting
API Automation Integration