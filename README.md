# Cucumber Framework – BDD Automation Testing

A Behavior-Driven Development (BDD) automation testing framework built using **Java, Selenium WebDriver, Cucumber, and Maven**.

## 📌 Project Overview

This project demonstrates how to automate web application test scenarios using the Cucumber BDD framework. It uses Gherkin syntax to write test scenarios in simple, human-readable language.

## 🚀 Key Features

- BDD-based automation testing
- Feature files using Gherkin syntax
- Step Definition implementation
- Selenium WebDriver integration
- Test execution using Cucumber Runner
- Maven-based dependency management
- Reusable and maintainable test structure

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Selenium WebDriver | Browser automation |
| Cucumber | BDD testing framework |
| Gherkin | Writing test scenarios |
| Maven | Build and dependency management |
| JUnit / TestNG | Test execution (as configured) |
| Eclipse IDE | Development environment |

## 📂 Project Structure

```text
cucumber-framework/
│
├── BBD-ayush/
│   ├── pom.xml
│   └── src/
│       ├── main/
│       └── test/
│           ├── java/
│           │   ├── runner/
│           │   ├── steps/
│           │   └── base/
│           │
│           └── resources/
│               └── Features/
│                   ├── loginsteps.feature
│                   └── Addtocartsteps.feature
│
└── README.md
```

*Note: Adjust the folder structure if your repository has a different layout.*

## ⚙️ Prerequisites

Make sure you have installed:

- Java JDK
- Eclipse IDE or IntelliJ IDEA
- Apache Maven
- Google Chrome browser
- Git

## ▶️ How to Run the Project

**1. Clone the repository**

```bash
git clone https://github.com/shaurya2020/cucumber-framework.git
```

**2. Open the project**

Import the project into Eclipse as an Existing Maven Project.

**3. Update Maven dependencies**

Right-click the project → Maven → Update Project.

**4. Execute the tests**

Run the Cucumber Test Runner class as a JUnit or TestNG test, depending on your configuration.

Alternatively, use:

```bash
mvn clean test
```

## 🧪 Test Scenarios

The project includes examples of:

- Login functionality testing
- Add-to-cart functionality testing
- Positive and negative test scenarios

## 📖 BDD Example

**Feature File:**

```gherkin
Feature: Login Functionality

  Scenario: Verify user login
    Given user is on the login page
    When user enters valid credentials
    And user clicks on the login button
    Then user should successfully log in
```

## 🎯 Learning Objectives

- Understand Behavior-Driven Development.
- Write test scenarios using Gherkin.
- Connect feature files with step definitions.
- Automate browser actions using Selenium.
- Execute test cases through Maven.

## 👨‍💻 Author

**Ayush Maurya**

GitHub: [shaurya2020](https://github.com/shaurya2020)

---

⭐ If you find this project useful, consider giving it a star!
