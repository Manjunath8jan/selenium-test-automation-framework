# Hybrid Test Automation Framework

A robust, scalable, and maintainable hybrid (Web UI & API) test automation framework built with Java, Maven, Selenium WebDriver, Cucumber BDD, TestNG, and RestAssured.

## 📋 Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Configuration](#configuration)
- [Test Execution](#test-execution)
- [Reporting](#reporting)
- [Best Practices](#best-practices)
- [Contributing](#contributing)

## ✨ Features

- **Hybrid Testing**: Supports both Web UI and API testing in a single framework
- **BDD Approach**: Cucumber-based behavior-driven development with Gherkin syntax
- **Page Object Model**: Clean separation of test logic and page interactions
- **Data-Driven Testing**: JSON-based test data management
- **Cross-Browser Support**: Chrome, Firefox, Edge, and Safari
- **Parallel Execution**: TestNG-based parallel test execution
- **Comprehensive Reporting**: HTML, JSON, and XML reports with screenshots
- **Configuration Management**: Externalized configuration via properties files
- **Screenshot Capture**: Automatic screenshot capture on test failures
- **Logging**: Structured logging with different log levels

## 🛠 Technology Stack

- **Java**: 11+
- **Build Tool**: Maven 3.6+
- **UI Automation**: Selenium WebDriver 4.15.0
- **BDD Framework**: Cucumber 7.14.0
- **Test Runner**: TestNG 7.8.0
- **API Testing**: RestAssured 5.3.2
- **Reporting**: Maven Cucumber Reporting Plugin 5.7.6
- **JSON Processing**: Jackson 2.15.2
- **Driver Management**: WebDriverManager 5.5.3
- **Dependency Injection**: PicoContainer 2.15

## 📁 Project Structure

```
hybrid-test-automation-framework/
├── pom.xml
├── README.md
├── src/
│   ├── main/java/com/example/
│   │   ├── hooks/
│   │   │   └── Hooks.java
│   │   ├── pages/
│   │   │   ├── HomePage.java
│   │   │   └── LoginPage.java
│   │   └── utils/
│   │       ├── ApiUtils.java
│   │       ├── ConfigReader.java
│   │       ├── DriverFactory.java
│   │       ├── ElementUtils.java
│   │       ├── JsonDataReader.java
│   │       ├── LoggingUtils.java
│   │       └── ScreenshotUtils.java
│   └── test/
│       ├── java/com/example/
│       │   ├── runners/
│       │   │   ├── ApiTestRunner.java
│       │   │   ├── SmokeTestRunner.java
│       │   │   ├── TestRunner.java
│       │   │   └── UITestRunner.java
│       │   └── stepdefinitions/
│       │       ├── ApiStepDefinitions.java
│       │       ├── EnhancedApiStepDefinitions.java
│       │       ├── EnhancedLoginStepDefinitions.java
│       │       └── LoginStepDefinitions.java
│       └── resources/
│           ├── config.properties
│           ├── testdata.json
│           ├── testng.xml
│           └── features/
│               ├── APITesting.feature
│               └── Login.feature
└── target/
    ├── cucumber-reports/
    └── screenshots/
```

## 📋 Prerequisites

- **Java Development Kit (JDK)**: Version 11 or higher
- **Apache Maven**: Version 3.6 or higher
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code
- **Git**: For version control
- **Web Browsers**: Chrome, Firefox, Edge (drivers managed automatically)

## 🚀 Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository-url>
cd hybrid-test-automation-framework
```

### 2. Install Dependencies

```bash
mvn clean install
```

### 3. Verify Setup

```bash
mvn test -Dtest=TestRunner
```

## ⚙️ Configuration

### config.properties

Update `src/test/resources/config.properties` with your environment settings:

```properties
# Browser Configuration
browser=chrome
headless=false
implicitWait=10
explicitWait=20
pageLoadTimeout=30

# Application URLs
baseUrl=https://the-internet.herokuapp.com
apiBaseUrl=https://reqres.in/api

# Test Data Configuration
testDataFile=testdata.json
screenshotPath=target/screenshots

# Environment Configuration
environment=QA

# API Configuration
api.timeout=30
api.contentType=application/json

# Reporting Configuration
report.title=Hybrid Test Automation Framework Report
report.name=Test Execution Report

# Parallel Execution Configuration
thread.count=3
parallel.mode=methods

# Screenshot Configuration
screenshot.onFailure=true
screenshot.onPass=false
```

### Test Data

Update `src/test/resources/testdata.json` with your test data:

```json
{
  "users": {
    "validUser": {
      "username": "tomsmith",
      "password": "SuperSecretPassword!"
    },
    "invalidUser": {
      "username": "invaliduser",
      "password": "wrongpassword"
    }
  },
  "api": {
    "endpoints": {
      "users": "/users",
      "login": "/login",
      "register": "/register"
    }
  }
}
```

## 🏃‍♂️ Test Execution

### Run All Tests

```bash
mvn clean test
```

### Run Smoke Tests

```bash
mvn clean test -Dtest=SmokeTestRunner
```

### Run API Tests Only

```bash
mvn clean test -Dtest=ApiTestRunner
```

### Run UI Tests Only

```bash
mvn clean test -Dtest=UITestRunner
```

### Run Tests with Tags

```bash
# Run smoke tests
mvn test -Dcucumber.filter.tags="@Smoke"

# Run regression tests
mvn test -Dcucumber.filter.tags="@Regression"

# Run API tests
mvn test -Dcucumber.filter.tags="@API"

# Run UI tests
mvn test -Dcucumber.filter.tags="@UI"
```

### Run Tests with Different Browsers

```bash
# Chrome (default)
mvn test -Dbrowser=chrome

# Firefox
mvn test -Dbrowser=firefox

# Edge
mvn test -Dbrowser=edge

# Headless mode
mvn test -Dheadless=true
```

### Parallel Execution

```bash
# Run tests in parallel with custom thread count
mvn test -Dthread.count=5
```

## 📊 Reporting

### Generate Reports

```bash
mvn verify
```

This command will:
1. Execute all tests
2. Generate Cucumber JSON reports
3. Create HTML reports using maven-cucumber-reporting plugin

### Report Locations

- **HTML Reports**: `target/cucumber-reports/index.html`
- **JSON Reports**: `target/cucumber-reports/Cucumber.json`
- **XML Reports**: `target/cucumber-reports/Cucumber.xml`
- **Screenshots**: `target/screenshots/`

### View Reports

Open `target/cucumber-reports/index.html` in your browser to view the comprehensive test report.

## 🎯 Best Practices

### Writing Tests

1. **Use Page Object Model**: Keep page interactions separate from test logic
2. **Follow BDD Principles**: Write clear, readable Gherkin scenarios
3. **Data-Driven Approach**: Use JSON files for test data
4. **Proper Assertions**: Use meaningful assertion messages
5. **Clean Code**: Follow Java coding standards and conventions

### Test Organization

1. **Logical Grouping**: Organize tests by feature or functionality
2. **Tagging Strategy**: Use appropriate Cucumber tags for test categorization
3. **Naming Conventions**: Use descriptive names for scenarios and steps
4. **Reusability**: Create reusable step definitions and utility methods

### Configuration Management

1. **Environment-Specific**: Use different property files for different environments
2. **Externalized Config**: Keep all configuration in properties files
3. **Sensitive Data**: Use environment variables for sensitive information
4. **Version Control**: Don't commit sensitive configuration data

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 📞 Support

For questions and support, please contact:
- Email: support@example.com
- Documentation: [Wiki](https://github.com/your-repo/wiki)
- Issues: [GitHub Issues](https://github.com/your-repo/issues)

---

**Happy Testing! 🚀**