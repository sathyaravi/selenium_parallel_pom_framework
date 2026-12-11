## Selenium_parallel_pom_framework

Test automation framework for [automationexercise.com](https://automationexercise.com/), built with Java, Selenium WebDriver, TestNG, and the Page Object Model.


## Project Overview

This project demonstrates parallel test execution using TestNG and ThreadLocal.

ThreadLocal provides separate WebDriver instance for each thread ensuring test isolation, flakiness and prevent browser interferences during parallel execution.

The initial implementation:

-**Valid Login** - Verifies successful login
-**Invalid Login** - Verifies error message for wrong credentials


Both Scenarios are added and configured to run in parallel using testng.xml

This project will be extended with additional test scenarios and framework enhancements.


## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 25 |
| UI Automation | Selenium for Java |
| Test Framework | TestNG |
| Design Pattern | Page Object Model |
| Build Tool | Maven |

## Project Structure

```
src/
├── main/java/pages/        # Page Objects (LoginPage)
└── test/
    ├── java/
    │   ├── base/           # BaseTest (browser setup/teardown)
    │   └── tests/          # LoginTest
    └── resources/
        └── testng.xml      # Suite configuration to run the tests in parallel
		|__ config.properties.example #template for local settings	
```
## Design Decisions
-**ThreadLocal WebDriver** : one browser per thread , quit and removed in  `@AfterMethod(alwaysRun=true)` so nothing leaks
-**Explicit Wait only**: no implicit waits or no Thread.sleep added
-**Assertions**: Assertions added in tests
-**Config**: URL and credentials come from config.properties which is not committed.A '-D' system property or environment variable overrides the file.

## Current Coverage

- [x] LoginPage tested with valid and invalid inputs.

## Future Enhancements


- Data-driven login tests
- Create the test user through the API before the UI tests
- Run in CI

## How to Run

Prerequisites: JDK 25, Maven, Selenium

1. Copy `src/test/resources/config.properties.example` to `config.properties` and fill in your values.
2. Run:
```bash
mvn test
```

## Author

**Sathya Ravichandran**, QA Automation Engineer
[LinkedIn](https://www.linkedin.com/in/sathyakk) · [GitHub](https://github.com/sathyaravi)
