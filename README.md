# Capstone Project – Cucumber & TestNG Hybrid Automation Framework

This repository contains a comprehensive Selenium Automation Framework and an API Testing Collection built for the Capstone Project. It uses a Hybrid Framework structure combining the **Page Object Model (POM)** pattern, **Cucumber BDD** Gherkin features, and **TestNG** execution.

---

## Table of Contents
1. [Objectives](#objectives)
2. [Tech Stack & Prerequisites](#tech-stack--prerequisites)
3. [Project Directory Structure](#project-directory-structure)
4. [Design & Best Practices](#design--best-practices)
5. [How to Run UI Automation Tests](#how-to-run-ui-automation-tests)
6. [Test Reporting (Extent Reports)](#test-reporting-extent-reports)
7. [API Testing with Postman](#api-testing-with-postman)

---

## Objectives
- Automate major customer modules of the **Automation Exercise** website (`https://automationexercise.com/`):
  - **Signup Module**: Valid/existing email registration, account creation and deletion.
  - **Login Module**: Valid/invalid credentials authentication and logout.
  - **Products Module**: Keyword search, detailed page assertions, category filtering.
  - **Cart Module**: Access verification, quantity updates, item removal, price calculation.
  - **Checkout Module**: Checkout path, delivery address verification, order review, payment, and final placement.
  - **Contact Us Module**: Contact form submissions, file uploads, browser alert handling.
- Conduct CRUD operations against the **JSONPlaceholder API** (`https://jsonplaceholder.typicode.com/users`) with JavaScript validation tests.

---

## Tech Stack & Prerequisites
* **Language**: Java 8 (or above)
* **Testing Library**: TestNG (v7.8.0)
* **BDD Framework**: Cucumber Java/TestNG (v7.14.0)
* **Web Automation**: Selenium WebDriver (v4.15.0)
* **Build Tool**: Maven
* **Reporting**: ExtentReports (v5.1.1) with Cucumber 7 Adapter
* **Driver Management**: WebDriverManager (v5.6.2) for automatic binary handling
* **API Testing Tool**: Postman (collection JSON provided)

---

## Project Directory Structure

```text
Cucumber_TestNG_Project
│
├── src
│   ├── main
│   │   └── java
│   │       ├── base
│   │       │   └── BaseClass.java              # Base wrapper for UI operations and PageFactory init
│   │       ├── pages
│   │       │   ├── HomePage.java               # Page Object: Navigation headers and logout
│   │       │   ├── LoginPage.java              # Page Object: Login, signup and registration forms
│   │       │   ├── ProductPage.java            # Page Object: Product search, details, category sidebars
│   │       │   ├── CartPage.java               # Page Object: Items table, quantities and deletion
│   │       │   ├── CheckoutPage.java           # Page Object: Checkout comments, address verification, payment
│   │       │   └── ContactUsPage.java          # Page Object: Contact form, file uploads, alert handling
│   │       └── utilities
│   │           ├── ConfigReader.java           # Properties loader helper
│   │           ├── DriverFactory.java          # ThreadLocal driver lifecycle manager
│   │           ├── ScreenshotUtil.java         # Captures local failure images and byte attachments
│   │           └── WaitUtils.java              # Explicit wait wrappers for asynchronous elements
│   │
│   └── test
│       ├── java
│       │   ├── hooks
│       │   │   └── Hooks.java                  # Cucumber driver setup/teardown & failure screenshots
│       │   ├── runners
│       │   │   └── TestRunner.java             # TestNG runner with Cucumber options and reports configuration
│       │   └── stepDefinitions
│       │       ├── CheckoutSteps.java          # Cart & Checkout step bindings
│       │       ├── ContactUsSteps.java         # Contact us & upload step bindings
│       │       ├── LoginSteps.java             # Signup, login & logout step bindings
│       │       └── SearchSteps.java            # Search & category step bindings
│       │
│       └── resources
│           ├── config
│           │   └── config.properties           # Driver properties, URL, timeouts
│           ├── features
│           │   ├── Checkout.feature            # Gherkin scenarios for checkout flows
│           │   ├── ContactUs.feature           # Gherkin scenarios for contact form & uploads
│           │   ├── Login.feature               # Gherkin scenarios for signup and logins
│           │   └── Search.feature              # Gherkin scenarios for search and categories
│           ├── extent.properties               # ExtentReports adapter configuration
│           └── sample.txt                      # Sample attachment for file upload testing
│
├── JSONPlaceholder_API.postman_collection.json # API CRUD automation collection
├── pom.xml                                     # Maven dependencies and plugin builds
└── testng.xml                                  # TestNG suite xml mapping to TestRunner
```

---

## Design & Best Practices

1. **Page Object Model (POM)**: Page representations reside under `src/main/java/pages`. UI interactions and validations are encapsulated as reusable methods, separating test scripts from page-specific structures.
2. **Explicit Waits**: Managed in `WaitUtils.java` to synchronize elements before executing clicks or typing. This avoids flaky tests due to network speeds or slow page renders.
3. **Thread-Safe Driver Factory**: Managed using Java `ThreadLocal` in `DriverFactory.java`. This guarantees each execution thread operates on its independent browser instance.
4. **Dynamic Data Generation**: In `LoginSteps.java`, new user registrations dynamically append `System.currentTimeMillis()` to email usernames to prevent registration failures during repeated test executions.
5. **Robust Assertions**: Assertions are handled using TestNG assertions inside step definitions to keep POM page actions lightweight and focused solely on UI actions.

---

## How to Run UI Automation Tests

### 1. Via Command Line (Maven)
Open the root project directory and execute:
```bash
mvn clean test
```
This automatically runs the maven build lifecycle, compiles classes, launches the TestNG execution suite outlined in `testng.xml`, and triggers the Cucumber features.

### 2. Via Eclipse / IDE
- Import the project folder as an **Existing Maven Project**.
- Right-click `testng.xml` and select **Run As -> TestNG Suite**.
- Alternatively, run `src/test/java/runners/TestRunner.java` directly as a TestNG test.

---

## Test Reporting (Extent Reports)
After completion, detailed reports are compiled:
- **Extent Spark Report (HTML)**: Located at `target/cucumber-reports/extent-report.html`. This report provides a beautiful dashboard dashboard, details step-by-step results, and **embeds inline screenshots for any failing steps**.
- **Cucumber HTML Report**: Located at `target/cucumber-reports/cucumber-pretty.html`.
- **Failure Screenshots**: Raw screenshot files are saved under `target/screenshots/` with names structured as `[Scenario_Name]_[Timestamp].png`.

---

## Jenkins Integration

The project includes a `Jenkinsfile` for easy integration with Jenkins CI/CD pipelines.

### Setup Steps:
1. **Jenkins Environment**: Ensure Jenkins is installed and running.
2. **Plugins Required**:
   - Pipeline Plugin
   - Maven Integration Plugin
   - TestNG Results Plugin (optional, for viewing results in Jenkins)
   - Cucumber Reports Plugin (optional)
3. **Tools Configuration**: Configure Maven and JDK in **Manage Jenkins -> Global Tool Configuration**. Ensure the names match those used in the `Jenkinsfile` (e.g., `Maven 3.x` and `JDK 11`).
4. **Create Pipeline**:
   - Create a new "Pipeline" project in Jenkins.
   - Under the **Pipeline** section, select **Pipeline script from SCM**.
   - Select **Git**, provide the repository URL, and set the script path to `Jenkinsfile`.
5. **Execution**: Run the build. Jenkins will:
   - Check out the code.
   - Run `mvn clean compile`.
   - Run `mvn test`.
   - Archive the `extent-report.html` as a build artifact.

---

## Continuous Integration

### 1. Jenkins Integration
The project includes a `Jenkinsfile` for local or private server execution. See the [Jenkins Integration](#jenkins-integration) section for setup details.

### 2. GitHub Actions (Cloud Hosting)
The project is pre-configured with **GitHub Actions** for free cloud execution.
- **Workflow**: Defined in `.github/workflows/maven.yml`.
- **Automatic Execution**: Runs on every push to `main` or `master` branches.
- **Manual Execution**: Can be triggered from the "Actions" tab in GitHub.
- **Artifacts**: Extent Reports and failure screenshots are automatically uploaded to the build summary.

---

## API Testing with Postman

### 1. Overview
The Postman Collection (`JSONPlaceholder_API.postman_collection.json`) targets `https://jsonplaceholder.typicode.com` to test CRUD operations for user data:
- **GET (Retrieve Users)**: Checks response status `200` and validates that the root element is a JSON array containing user elements.
- **POST (Create User)**: Sends name/email in a JSON body, verifies status code `201`, and validates that the created user response has the matching fields and an ID.
- **PUT (Update User)**: Submits name/email changes to user `1`, verifies status code `200`, and validates the modified values.
- **DELETE (Remove User)**: Deletes user `1` and verifies status code `200`.

### 2. Executing the API Collection
- Open **Postman**.
- Click **Import** (top left) and select the `JSONPlaceholder_API.postman_collection.json` file.
- Hover over the imported `JSONPlaceholder API Collection` and click **Run**.
- Click **Run JSONPlaceholder API Collection** to run all CRUD tests via Collection Runner. Verify all tests pass with 100% success rate.
