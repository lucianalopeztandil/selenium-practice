# UI Test Automation Framework - Selenium + TestNG

Scalable UI test automation framework built with Selenium WebDriver and TestNG. 
Implements the Page Object Model design pattern and integrates Allure reporting 
for test result visualization.

## Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- Allure Reports

## Framework Architecture

The project follows the Page Object Model (POM) design pattern to ensure:

- Separation of concerns
- Reusability
- Maintainability
- Scalability

Project structure includes:

- base: WebDriver initialization and configuration
- pages: Page Object classes
- tests: Test classes
- utils: Utility/helper classes
- testng.xml: Suite configuration

  ## How to Execute Tests

Run tests using Maven:

mvn clean test

Or execute a specific suite:

mvn clean test -DsuiteXmlFile=testng.xml

## Generate Allure Report

After test execution:

allure serve allure-results

## Future Improvements

- CI/CD pipeline integration
- Parallel execution optimization
- Dockerized test execution
- Environment-based configuration

