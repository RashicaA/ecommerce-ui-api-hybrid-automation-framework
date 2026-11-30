# E-Commerce UI + API Hybrid Automation Framework

Hybrid test automation framework for [automationexercise.com](https://automationexercise.com), built with Java, Selenium, TestNG and Maven using the Page Object Model.

> Status: work in progress. API testing, reporting and CI/CD are planned.

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model

## Project Structure
src/main/java/com/ecommerce/qa/
- base/    - TestBase (browser setup, config loading)
- config/  - config.properties (URL, browser, etc.)
- pages/   - Page classes (Home, Login, Products, Cart, Registration)

## Prerequisites
- JDK 11 or higher
- Maven
- Chrome browser

## How to Run
mvn clean test

## Planned Work
- UI test cases (signup, login, product search, cart)
- API tests with REST Assured
- Extent/Allure reporting
- CI/CD: GitHub Actions and Jenkins pipelines