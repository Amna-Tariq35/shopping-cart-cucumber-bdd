# Shopping Cart – Cucumber BDD Testing

## 1. Project Description

This project demonstrates Behaviour Driven Development (BDD) using Cucumber 7, Java 17+, Maven and JUnit 5.

The Shopping Cart application supports:

- Adding and removing products.
- Increasing the quantity of existing products.
- Calculating cart subtotal and total.
- Applying discount codes.
- Calculating shipping charges.
- Validating invalid operations and handling expected errors.

## 2. Technologies Used

- Java 17+
- Apache Maven
- Cucumber 7
- JUnit 5
- PicoContainer
- Gherkin
- Git and GitHub

## 3. Prerequisites

Make sure the following are installed:

- Java 17 or higher
- Maven 3.8 or higher
- Git

Verify the installations using:

```powershell
java -version
mvn -version
git --version
```

## 4. Project Structure

```text
shopping-cart/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── shop/
│   │           └── Cart.java
│   └── test/
│       ├── java/
│       │   ├── runner/
│       │   │   └── RunCucumberTest.java
│       │   ├── steps/
│       │   │   └── CartSteps.java
│       │   └── support/
│       │       ├── World.java
│       │       └── Hooks.java
│       └── resources/
│           ├── features/
│           │   └── cart.feature
│           └── junit-platform.properties
├── reports/
│   ├── cucumber.html
│   └── cucumber.json
├── screenshots/
│   ├── undefined-steps.png
│   ├── html-report.png
│   ├── all-tests-passed.png
│   ├── smoke-tests-passed.png
│   ├── regression-tests-passed.png
│   └── negative-tests-passed.png
├── pom.xml
└── README.md
```

## 5. Running the Tests

Open the project directory in the terminal:

```powershell
cd shopping-cart
```

Run all test scenarios:

```powershell
mvn test
```

Clean previous build files and run all tests:

```powershell
mvn clean test
```

## 6. Running Tests Using Tags

The project uses Cucumber tags to execute specific groups of scenarios.

**Run smoke tests:**

```powershell
mvn test '-Dcucumber.filter.tags=@smoke'
```

**Run regression tests:**

```powershell
mvn test '-Dcucumber.filter.tags=@regression'
```

**Run negative tests:**

```powershell
mvn test '-Dcucumber.filter.tags=@negative'
```

**Run all tests except negative tests:**

```powershell
mvn test '-Dcucumber.filter.tags=not @negative'
```

## 7. Test Reporting

Cucumber is configured to generate HTML and JSON test reports.

After executing the tests, reports are generated at:

```text
target/cucumber-reports/cucumber.html
target/cucumber-reports/cucumber.json
```

Copies of the generated reports are included in the project's `reports/` directory.

Open `reports/cucumber.html` in a web browser to view the detailed test execution report.

## 8. Test Coverage

The project covers the following scenarios and features:

- Adding a single item to the shopping cart.
- Adding the same item multiple times.
- Removing items from the cart.
- Verifying that removed items are no longer present.
- Calculating the total of an empty cart.
- Calculating subtotal for multiple products.
- Applying shipping charges.
- Providing free shipping when the eligible threshold is reached.
- Applying SAVE10 and SAVE20 discount codes.
- Testing discount eligibility and boundary conditions.
- Handling invalid discount codes.
- Validating zero quantity and maximum item quantity.
- Using DataTables to add multiple products.
- Using Scenario Outline with multiple Examples.
- Using custom Cucumber Parameter Types for monetary values.
- Sharing test state through PicoContainer and a common World class.
- Using Before, After and AfterStep hooks.
- Executing tests using Cucumber tags.
- Generating HTML and JSON test reports.

## 9. Screenshots

The `screenshots/` directory contains evidence of:

- Undefined step definitions generated during initial test development.
- Cucumber HTML test report.
- Successful execution of all test scenarios.
- Successful smoke test execution.
- Successful regression test execution.
- Successful negative test execution.

