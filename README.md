# UI Automated Tests (The Internet Herokuapp)

Automated UI tests built from scratch using **Java**, **Selenium WebDriver**, **TestNG**, and **Maven**.

## Tech Stack
* **Language:** Java
* **UI Automation:** Selenium WebDriver
* **Test Runner:** TestNG
* **Build Tool:** Maven
* **Logging:** Log4j
* **Reporting:** Allure Report

## Architecture & Design Patterns
* **Page Object Model (POM):** Separation of page locators, actions, and test logic.
* **Custom Element Wrappers:** Abstraction over standard `WebElement` (`Button`, `TextInput`, `Label`, `Container`, `Slider`, etc.) with built-in explicit waits and logging.
* **Singleton Pattern:** Centralized WebDriver lifecycle management with lazy initialization (`DriverSingleton`).
* **Factory Pattern:** Cross-browser driver initialization (`BrowserFactory`).
* **Data-Driven Testing:** Parameterized tests using TestNG `@DataProvider` and external `.properties` configurations.

## Covered Test Scenarios
* Form Authentication (Positive & Negative Login)
* JavaScript Alerts (Alert, Confirm, Prompt)
* Multiple Windows & Tabs Handling
* Nested Frames & TinyMCE iFrame Interaction
* Mouse Hover & Dynamic Elements (`Actions`)
* Horizontal Slider (`Keys` interaction & boundary values)

## How to Run Tests
Run the full test suite via Maven from the project root:
```bash
mvn clean test -Denv=config -Dtestdata=data
```
Generate and open Allure report:
```bash
mvn allure:serve
```