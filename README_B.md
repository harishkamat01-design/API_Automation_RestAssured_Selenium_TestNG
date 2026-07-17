# API_Automation_RestAssured_Selenium_TestNG - FolderB_Execution

[![GitHub repo size](https://img.shields.io/github/repo-size/harishkamat01-design/API_Automation_RestAssured_Selenium_TestNG)](https://github.com/harishkamat01-design/API_Automation_RestAssured_Selenium_TestNG)
[![Language](https://img.shields.io/github/languages/top/harishkamat01-design/API_Automation_RestAssured_Selenium_TestNG)](https://github.com/harishkamat01-design/API_Automation_RestAssured_Selenium_TestNG)

## Overview

This folder, **FolderB_Execution**, is the **execution engine** of the API and UI automation framework. It contains all the runnable code, including test scripts, page objects, API endpoints, and utilities. This is where the actual test logic resides and is organized for execution.

The framework integrates **RestAssured** for API automation, **Selenium WebDriver** for UI automation, and **TestNG** for test execution and reporting. It follows the Maven standard directory layout to provide a logical separation between code and resources.

## Features

*   **API Automation:** RestAssured-based test suites for REST API validation
*   **UI Automation:** Selenium WebDriver with Page Object Model (POM)
*   **Test Management:** TestNG annotations, groups, and parallel execution
*   **Data-Driven Testing:** Support for external data sources (Excel, JSON)
*   **Reporting:** Comprehensive TestNG reports with logging
*   **Integration:** Combined API + UI end-to-end test scenarios
*   **Maven Integration:** Dependency management and build automation

## Curriculum Map

| Module | Topic | Key Components/Files | Learning Outcome |
| :--- | :--- | :--- | :--- |
| **1** | **API Automation** | `src/test/java/api/` (Endpoints, Models, Utils) | Learn to automate REST API testing with RestAssured. |
| **2** | **UI Automation** | `src/test/java/web/` (PageObjects, Components) | Master Selenium WebDriver with Page Object Model. |
| **3** | **Test Execution** | `src/test/java/tests/` (APITests, WebTests, IntegrationTests) | Execute and manage test suites using TestNG. |
| **4** | **Test Configuration** | `src/test/resources/` (Config, testng.xml, TestData) | Configure test environments and data sources. |
| **5** | **Base Setup** | `src/test/java/base/` (BaseTest, BaseAPI, BasePage) | Setup common functionalities for all tests. |

## Folder Structure
![alt text](image.png)

![alt text](image-1.png)

![alt text](image-2.png)


## Repository Layout Diagram
FolderB_Execution/
│
├── pom.xml
│
├── src/
│   ├── test/java/
│   └── test/resources/
│       ├── config/
│       │   └── properties/
│       ├── base/
│       ├── api/
│       ├── web/
│       ├── testng.xml
│       ├── BaseTest/
│       ├── endpoints/
│       ├── pageObjects/
│       ├── BaseAPI/
│       ├── models/
│       ├── components/
│       ├── log4j2.xml
│       ├── BasePage/
│       ├── utils/
│       └── testData/
│
├── reports/
│
└── run-tests/
    ├── run-tests/
    ├── README.md
    ├── .bat
    └── .sh



## Explain Each and Every Folder with All the `.java` Files

### `src/test/java/base/`
Contains base classes that provide common setup and utilities for all tests.

*   **`BaseTest.java`**: Parent class for all test classes. Contains `@BeforeSuite`/`@BeforeMethod` for WebDriver and API setup, `@AfterMethod`/`@AfterSuite` for teardown, and common utilities for reporting and assertions.
*   **`BaseAPI.java`**: Base class for API-related operations. Initializes RestAssured base URI, common headers, and authentication tokens. Provides reusable API request and response handling methods.
*   **`BasePage.java`**: Base class for Page Objects. Contains WebDriver instance, wait methods (implicit, explicit, fluent), and common UI interaction helpers.

### `src/test/java/api/`
API Automation Layer - contains all API-related code.

#### `endpoints/`
Classes representing specific API endpoints.

*   **`UserEndpoints.java`**: Contains methods to interact with user-related API endpoints (GET, POST, PUT, DELETE for users).
*   **`ProductEndpoints.java`**: Product API methods for CRUD operations.
*   **`OrderEndpoints.java`**: Order management API methods.

#### `models/`
POJO (Plain Old Java Object) classes for serialization/deserialization.

*   **`User.java`**: User model with fields (id, name, email, etc.) and getters/setters.
*   **`Product.java`**: Product model with fields (id, name, price, description).
*   **`Order.java`**: Order model with fields (orderId, userId, productList, totalAmount).

#### `utils/`
API-specific utilities and helpers.

*   **`AuthUtil.java`**: Handles authentication (Basic Auth, OAuth2, JWT token generation/validation).
*   **`PayloadManager.java`**: Builds JSON request bodies using POJO classes or JSON strings.
*   **`ResponseUtils.java`**: Parses API responses, extracts specific fields, and validates response structure.

### `src/test/java/web/`
UI Automation Layer - contains all Selenium WebDriver related code.

#### `pageObjects/`
Page Object Model classes for different web pages.

*   **`LoginPage.java`**: Web elements and methods for the login page (enter username, enter password, click login).
*   **`DashboardPage.java`**: Methods to interact with the dashboard after login.
*   **`ProductPage.java`**: Actions related to product search, add to cart, and checkout.

#### `components/`
Reusable UI components used across multiple pages.

*   **`HeaderComponent.java`**: Navigation bar elements and methods.
*   **`FooterComponent.java`**: Footer links and information retrieval.

### `src/test/java/tests/`
TestNG test classes organized by test type.

#### `apiTests/`
API-only test classes.

*   **`UserAPITests.java`**: Tests for user CRUD operations (create, read, update, delete).
*   **`ProductAPITests.java`**: API tests for product management.

#### `webTests/`
UI-only test classes.

*   **`LoginTests.java`**: UI tests for login functionality (valid/invalid credentials).
*   **`CheckoutTests.java`**: UI tests for the checkout flow.

#### `integrationTests/`
End-to-end tests combining API and UI.

*   **`EndToEndTests.java`**: Full workflow tests (e.g., create user via API, login via UI, place order).
*   **`WorkflowTests.java`**: Complex business flow validations.

### `src/test/java/utils/`
Common utilities shared across API and UI tests.

*   **`ExcelUtils.java`**: Reads test data from Excel files for data-driven testing.
*   **`TestUtils.java`**: Common helpers (take screenshot, wait for element, random data generation).
*   **`LogUtils.java`**: Logging utility for consistent logging across the framework.

### `src/test/resources/`
Configuration and resource files.

*   **`config.properties`**: Environment-specific configurations (base URL, API key, browser type, timeout values).
*   **`testng.xml`**: Main TestNG suite defining all test classes, groups, and parallel execution settings.
*   **`testng-api.xml`**: TestNG suite configured to run only API tests.
*   **`testng-web.xml`**: TestNG suite configured to run only UI tests.
*   **`log4j2.xml`**: Logging framework configuration (log levels, appenders, file locations).
*   **`testData/`**: External test data files (Excel, JSON, CSV) for data-driven testing.
*   **`reports/`**: Automatically generated test execution reports (HTML, XML).

## Getting Started

### Prerequisites

*   **Java Development Kit (JDK)** 8 or higher
*   **Apache Maven** installed and configured
*   **Git** installed
*   **Eclipse** or **IntelliJ IDEA** (recommended)
*   **ChromeDriver** or **WebDriverManager** (for UI tests)

### Installation & Setup

1.  **Clone the Repository:**
    ```bash
    git clone https://github.com/harishkamat01-design/API_Automation_RestAssured_Selenium_TestNG.git
    cd API_Automation_RestAssured_Selenium_TestNG/FolderB_Execution

2. **Build the Project:** mvn clean install

3. **Configure Environment:**
    Update src/test/resources/config.properties with your environment-specific values:
    
    properties:

    api.base.url=http://your-api-url.com
    web.base.url=http://your-web-url.com
    browser=chrome
    api.key=your-api-key
    timeout=10
4.Import to IDE:
    For Eclipse: File → Import → Existing Maven Projects
    For IntelliJ: File → Open → Select pom.xml

### Usage
## Running Tests Using Maven
    1. Run all tests: mvn clean test
    2. Run only API tests: mvn clean test -Dgroups="api"
    3. Run only UI tests: mvn clean test -Dgroups="web"
    4. Run a specific test class: mvn clean test -Dtest="UserAPITests"
    5. Run tests in parallel: mvn clean test -Dparallel=methods -DthreadCount=4

### Running Tests Using TestNG Suite
    1. From IDE: Right-click on testng.xml → Run As → TestNG Suite
    2. From Command Line: java -cp "target/test-classes:target/dependency/*" org.testng.TestNG src/test/resources/testng.xml


### Running Tests Using Scripts
## Windows: 
    run-tests.bat
## Linux/Mac:
    ./run-tests.sh

### Generating Reports
    target/surefire-reports/ - Default TestNG reports

### Best Practices
    Page Object Model: Always create/update page object classes for new UI components. Keep test methods clean by delegating UI interaction to page objects.

    API Wrapper Classes: Use endpoint classes for all API calls. Avoid using RestAssured directly in test classes.

    Data-Driven Testing: Use @DataProvider with external data sources (Excel, JSON) for comprehensive test coverage.

    Test Independence: Each test should be independent and not rely on the execution order of other tests.

    Assertions: Always include meaningful assertion messages for better debugging.

    Logging: Include appropriate log statements at different levels (INFO, DEBUG, ERROR).

    Parallel Execution: Design tests to be thread-safe to leverage parallel execution capabilities.

    Version Control: Regularly commit changes with meaningful commit messages.

### Repository Layout
    The repository is organized to separate configuration, source code, data, and results:

    Configuration (pom.xml, resources/): Manages project dependencies, environment configuration, and test execution settings.

    Source Code (src/test/java/): Contains all executable test code organized by layer (base, api, web, tests, utils).

    Resources (src/test/resources/): Contains non-Java files including configuration, test data, and testNG suite files.

    Test Reports (target/surefire-reports/, test-output/): Automatically generated test execution reports and logs.

### Contributing
    The repository is organized to separate configuration, source code, data, and results:

    Configuration (pom.xml, resources/): Manages project dependencies, environment configuration, and test execution settings.

    Source Code (src/test/java/): Contains all executable test code organized by layer (base, api, web, tests, utils).

    Resources (src/test/resources/): Contains non-Java files including configuration, test data, and testNG suite files.

    Test Reports (target/surefire-reports/, test-output/): Automatically generated test execution reports and logs.

### Contributing
## Contributions are welcome! Here's how you can contribute:
    1. Fork the Repository
    2. Create a Feature Branch: git checkout -b feature/your-feature-name
    3. Add Your Code/Improvements
    4. Commit Your Changes: git commit -m "Add: Brief description"
    5. Push to Your Branch: git push origin feature/your-feature-name
    6. Open a Pull Request

### License
This project is open-source and available under the terms specified in the repository. Contact the repository owner, Harish Kamat, for more details.
