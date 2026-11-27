# Selenium Automation Framework

A modular UI automation framework built with **Java, Selenium WebDriver,
Cucumber, JUnit 5, and Maven**. It follows the Page Object Model (POM)
and provides reusable browser utilities, centralized configuration,
scenario-scoped data sharing, parallel execution, logging, screenshots,
and Cucumber reports.

## Technology Stack

  Technology           Version / purpose
  -------------------- ---------------------------------
  Java                 JDK 20 used during development
  Selenium WebDriver   4.27.0
  Cucumber             7.20.1
  JUnit 5              5.11.3
  Maven                Build and dependency management
  Log4j2               2.24.3
  Selenium Manager     Browser driver resolution

The framework uses **Cucumber with JUnit 5**, not TestNG. Selenium
Manager is used for driver management; WebDriverManager is not required.

## Features

-   Browser creation through `DriverFactory`, with browser selection
    from configuration.
-   Headless Chrome support.
-   Centralized configuration through `ConfigReader`.
-   Cucumber feature files, step definitions, tags, and a JUnit 5 suite
    runner.
-   Page Object Model with `BasePage`.
-   Centralized explicit waits through `WaitUtils`.
-   Scenario-scoped dependency injection using PicoContainer.
-   Shared scenario data through `ScenarioContext`, including
    required-key and type validation.
-   Test data loaded from `testdata.properties` through
    `TestDataReader`.
-   Reusable utilities for JavaScript, dropdowns, alerts, windows,
    Actions, frames, file upload/download, web tables, and cookies.
-   Custom framework exceptions.
-   Log4j2 logging.
-   Failure screenshot capture through Cucumber hooks.
-   Cucumber HTML and JSON reports.
-   Parallel scenario execution, configured for four workers.

## Architecture

The framework uses these layers:

1.  **Feature layer:** Gherkin scenarios describe application behavior.
2.  **Step-definition layer:** Java methods implement the feature steps.
3.  **Page layer:** Page Objects hold page-specific locators and
    actions.
4.  **Base page and utilities:** Common waits and reusable browser
    interactions.
5.  **Driver/configuration layer:** WebDriver creation and framework
    settings.
6.  **Support layer:** Hooks, scenario context, test data, exceptions,
    logging, and reporting.

### Key components

  Component                          Responsibility
  ---------------------------------- ----------------------------------------------------
  `DriverFactory`                    Creates and configures WebDriver
  `ConfigReader`                     Reads framework properties
  `BasePage`                         Common page-level functionality and utility access
  `WaitUtils`                        Reusable explicit wait operations
  `TestDataReader`                   Loads test data from the classpath
  `ScenarioContext`                  Stores data scoped to one scenario
  `Hooks`                            Browser setup/teardown and failure screenshots
  `TestRunner`                       Runs Cucumber through JUnit 5
  `FrameworkException`               Base custom runtime exception
  `BrowserInitializationException`   Browser startup failure exception

## Project Structure

This is a representative layout of the main components. The actual
project files and package names remain the source of truth.

``` text
SeleniumFramework/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/framework/
│   │   │   ├── factory/
│   │   │   │   └── DriverFactory.java
│   │   │   ├── pages/
│   │   │   │   ├── BasePage.java
│   │   │   │   └── LoginPage.java
│   │   │   └── utils/
│   │   │       ├── ConfigReader.java
│   │   │       ├── WaitUtils.java
│   │   │       ├── JavaScriptUtils.java
│   │   │       ├── DropdownUtils.java
│   │   │       ├── AlertUtils.java
│   │   │       ├── WindowUtils.java
│   │   │       ├── ActionsUtils.java
│   │   │       ├── FrameUtils.java
│   │   │       ├── UploadUtils.java
│   │   │       ├── DownloadUtils.java
│   │   │       ├── WebTableUtils.java
│   │   │       └── CookieUtils.java
│   │   └── resources/config.properties
│   └── test/
│       ├── java/com/framework/
│       │   ├── context/ScenarioContext.java
│       │   ├── hooks/Hooks.java
│       │   ├── models/User.java
│       │   ├── runner/TestRunner.java
│       │   └── stepdefinitions/
│       │       ├── LoginSteps.java
│       │       └── SharedDataSteps.java
│       └── resources/
│           ├── features/
│           ├── testdata.properties
│           └── junit-platform.properties
└── target/
    ├── cucumber-reports/
    └── downloads/
```

## Prerequisites

-   JDK (JDK 20 was used during development).
-   Apache Maven.
-   IntelliJ IDEA or another Java IDE.
-   Google Chrome for the currently configured Chrome runs.

Check the installations:

``` bash
java -version
mvn -version
```

## Configuration

Edit `src/main/resources/config.properties`:

``` properties
browser=chrome
url=https://www.saucedemo.com/
headless=true
explicitWait=10
```

  -----------------------------------------------------------------------
  Property                            Purpose
  ----------------------------------- -----------------------------------
  `browser`                           Browser to launch; must be
                                      supported by `DriverFactory` and
                                      installed

  `url`                               Application URL opened by the
                                      scenario setup

  `headless`                          Enables/disables headless Chrome

  `explicitWait`                      Default explicit wait timeout in
                                      seconds
  -----------------------------------------------------------------------

## Test Data

Test data is stored separately in
`src/test/resources/testdata.properties`. Example:

``` properties
validUsername=standard_user
validPassword=secret_sauce
```

`TestDataReader` loads values from the classpath. Do not commit real
passwords, tokens, or other secrets. Use environment variables or a
secure secrets store for sensitive values.

## Running Tests

From the project root:

``` bash
mvn clean test
```

To run without cleaning existing build output:

``` bash
mvn test
```

The JUnit 5 suite runner starts the configured Cucumber suite.

## Tags and Test Selection

Tags used in the project include `@regression`, `@smoke`, `@negative`,
and `@login`.

The current runner filter is:

``` java
@ConfigurationParameter(
    key = FILTER_TAGS_PROPERTY_NAME,
    value = "@regression and not @negative"
)
```

Therefore, the default suite selects regression scenarios and excludes
scenarios tagged `@negative`. Update the filter in `TestRunner` when a
different selection is needed.

## Reports and Screenshots

Cucumber report output is configured under:

``` text
target/cucumber-reports/cucumber.html
target/cucumber-reports/cucumber.json
```

The Cucumber hooks capture screenshots when scenarios fail and attach
them to the scenario output. Maven recreates the `target` directory when
`mvn clean test` is run.

## Parallel Execution

Parallel execution is configured in
`src/test/resources/junit-platform.properties`:

``` properties
cucumber.execution.parallel.enabled=true
cucumber.execution.parallel.config.strategy=fixed
cucumber.execution.parallel.config.fixed.parallelism=4
cucumber.execution.parallel.config.fixed.max-pool-size=4
```

Scenario-scoped context and separate WebDriver sessions are used to
isolate scenarios. Increase parallelism only after considering machine
capacity, application stability, test-data collisions, and shared
external resources.

## Implementation Guidelines

-   Keep page-specific locators and actions in Page Object classes.
-   Put generic browser operations in shared utilities or `BasePage`.
-   Prefer condition-based explicit waits over fixed sleeps.
-   Use `ScenarioContext` for data shared between step-definition
    classes in the same scenario. PicoContainer provides the
    scenario-scoped instance; unrelated scenarios should not share this
    data.
-   Use typed context retrieval where the expected object type is known.
-   Reuse existing utilities rather than duplicating browser interaction
    code.
-   Keep configuration and test data separate from step-definition code.

## Troubleshooting

  -----------------------------------------------------------------------
  Problem                             What to check
  ----------------------------------- -----------------------------------
  Browser does not start              Browser installation, `browser`
                                      property, and Selenium Manager
                                      driver resolution

  Wrong application opens             `url` in `config.properties`

  Element lookup or wait fails        Locator, page state, and wait
                                      condition

  Test data is missing                File location under
                                      `src/test/resources` and exact
                                      property key

  No scenarios run                    Cucumber tags and runner filter

  Report is missing                   Maven test result and
                                      `target/cucumber-reports`

  Download is missing                 Browser download preferences and
                                      `target/downloads`
  -----------------------------------------------------------------------

A browser/CDP compatibility warning is not necessarily a test failure.
Check the actual Maven test result and exit code.

## Planned / Potential Enhancements

These are possible next steps and are **not represented as completed
features**:

-   Complete and validate local-storage and session-storage utilities.
-   Review architecture and package boundaries.
-   Expand data-driven coverage with Cucumber DataTables and Scenario
    Outlines.
-   Integrate REST Assured API testing.
-   Add JDBC database validation where required.
-   Add a controlled retry strategy for appropriate transient failures.
-   Set up Jenkins CI/CD.
-   Add Docker and Selenium Grid.
-   Expand cross-browser execution in an environment with the required
    browsers.
-   Improve environment-specific configuration and documentation.

## Contributing

1.  Follow the existing package and naming conventions.
2.  Add page-specific behavior to Page Objects.
3.  Reuse shared utilities where possible.
4.  Keep test data and configuration external to step definitions.
5.  Add or update Gherkin scenarios for new behavior.
6.  Run relevant scenarios and the full regression suite before merging.

------------------------------------------------------------------------

**Project:** Selenium Automation Framework\
**Build:** Maven\
**Test framework:** Cucumber BDD + JUnit 5
