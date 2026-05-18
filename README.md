# 🚀 Selenium Parallel Automation Framework with Extent Reporting, Slf4J and Logback

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.x-green)
![TestNG](https://img.shields.io/badge/TestNG-7.x-red)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

Enterprise-grade Selenium automation framework built for **scalable**, **parallel**, and **maintainable** UI testing.

</div>

---

# 📌 Overview

This framework is designed using modern automation architecture principles and supports:

- ⚡ Parallel cross-browser execution
- 🧵 Thread-safe WebDriver handling using `ThreadLocal`
- 🧱 Page Object Model (POM)
- 📊 Extent HTML Reporting
- 📸 Automatic screenshot capture
- 🪵 Centralized structured logging
- ⚙️ Dynamic configuration management
- 🔥 Headless browser execution
- 🧪 Data-driven testing with TestNG

The framework is optimized for enterprise-scale automation projects and CI/CD integration.

---

# ✨ Key Features

| Feature | Description |
|---|---|
| ✅ Parallel Execution | Run tests concurrently across browsers |
| ✅ Thread-Safe Drivers | Uses `ThreadLocal<WebDriver>` |
| ✅ Multi-Browser Support | Chrome, Firefox, Edge |
| ✅ POM Architecture | Maintainable page abstraction |
| ✅ Dynamic Browser Selection | Runtime browser switching |
| ✅ Headless Mode | CI/CD-friendly execution |
| ✅ Extent Reports | Rich HTML execution reports |
| ✅ Screenshot Capture | Auto screenshots on failure |
| ✅ Structured Logging | SLF4J + Logback integration |
| ✅ Custom Exceptions | Centralized framework error handling |
| ✅ Data-Driven Testing | TestNG `@DataProvider` support |
| ✅ Enterprise Ready | Scalable clean architecture |

---

# 🏗️ Framework Architecture

```text
src
├── main
│   └── java
│       └── com.amalw
│           ├── base
│           │   └── BaseTest
│           │
│           ├── config
│           │   └── ConfigManager
│           │
│           ├── driver
│           │   ├── BrowserManager
│           │   └── DriverFactory
│           │
│           ├── enums
│           │   └── BrowserType
│           │
│           ├── exceptions
│           │   └── FrameworkException
│           │
│           ├── listeners
│           │   └── ExtentTestListener
│           │
│           ├── logging
│           │   └── FrameworkLogger
│           │
│           ├── pages
│           │   ├── BasePage
│           │   └── RegisterPage
│           │
│           ├── reports
│           │   ├── ExtentManager
│           │   ├── ExtentLogger
│           │   └── ExtentTestManager
│           │
│           └── utils
│               └── ScreenshotManager
│
├── test
│   └── java
│       └── com.amalw.tests
│           └── RegistrationTest
│
└── resources
    ├── config.properties
    ├── logback.xml
    └── testng.xml
---
```
# ⚙️ Tech Stack 

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Selenium WebDriver | Browser Automation |
| TestNG | Test Framework |
| Maven | Dependency Management |
| WebDriverManager | Driver Binary Management |
| Extent Reports | HTML Reporting |
| SLF4J | Logging API |
| Logback | Logging Framework |

---

# 📦 Maven Dependencies

```xml
<dependencies>

    <!-- Selenium -->
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.x.x</version>
    </dependency>

    <!-- TestNG -->
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.x.x</version>
        <scope>test</scope>
    </dependency>

    <!-- WebDriverManager -->
    <dependency>
        <groupId>io.github.bonigarcia</groupId>
        <artifactId>webdrivermanager</artifactId>
        <version>5.x.x</version>
    </dependency>

    <!-- Extent Reports -->
    <dependency>
        <groupId>com.aventstack</groupId>
        <artifactId>extentreports</artifactId>
        <version>5.x.x</version>
    </dependency>

    <!-- Logging -->
    <dependency>
        <groupId>org.slf4j</groupId>
        <artifactId>slf4j-api</artifactId>
        <version>2.x.x</version>
    </dependency>

    <dependency>
        <groupId>ch.qos.logback</groupId>
        <artifactId>logback-classic</artifactId>
        <version>1.x.x</version>
    </dependency>

</dependencies>
```

---

# 🔧 Configuration

## `config.properties`

```properties
base.url=http://localhost:5000
browser=firefox
pageLoadTimeout=30
headless=true
screenshot.dir=./screenshots
```

---

# 🌐 Supported Browsers

| Browser | Supported |
|---|---|
| Chrome | ✅ |
| Firefox | ✅ |
| Edge | ✅ |

---

# 🔥 Parallel Execution

The framework fully supports:

- ✅ Method-level parallel execution
- ✅ Cross-browser execution
- ✅ Thread-safe browser sessions
- ✅ Independent WebDriver instances

Implemented using:

```java
private static final ThreadLocal<WebDriver> tlDriver =
        new ThreadLocal<>();
```

## Benefits

- No driver collision between threads
- Independent browser sessions
- Scalable parallel execution
- Faster execution time

---

# 🧪 TestNG Parallel Suite

## `testng.xml`

```xml
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">

<suite name="ParallelRegistrationSuite"
       parallel="methods"
       thread-count="12">

    <listeners>
        <listener class-name=
            "com.amalw.listeners.ExtentTestListener"/>
    </listeners>

    <test name="ChromeTests">
        <parameter name="browser" value="chrome"/>
        <classes>
            <class name=
                "com.amalw.tests.RegistrationTest"/>
        </classes>
    </test>

    <test name="FirefoxTests">
        <parameter name="browser" value="firefox"/>
        <classes>
            <class name=
                "com.amalw.tests.RegistrationTest"/>
        </classes>
    </test>

    <test name="EdgeTests">
        <parameter name="browser" value="edge"/>
        <classes>
            <class name=
                "com.amalw.tests.RegistrationTest"/>
        </classes>
    </test>

</suite>
```

---

# 🚀 Running Tests

## ▶️ Run All Tests

```bash
mvn clean test
```

---

## ⚡ Run in Headless Mode

```bash
mvn clean test -Dheadless=true
```

---

## 🌐 Run Specific Browser

### Chrome

```bash
mvn clean test -Dbrowser=chrome
```

### Firefox

```bash
mvn clean test -Dbrowser=firefox
```

### Edge

```bash
mvn clean test -Dbrowser=edge
```

---

# 📊 Reporting

Extent Reports are automatically generated after execution.

## Report Location

```text
reports/index.html
```

## Report Features

- ✅ Pass/Fail Status
- ✅ Failure Stack Trace
- ✅ Execution Timeline
- ✅ Screenshot Attachments
- ✅ Browser Details
- ✅ Thread-Specific Logs

---

# 📸 Screenshot Capture

Screenshots are automatically captured on failures.

## Screenshot Structure

```text
screenshots/
└── RegistrationTest/
    └── testRegistration_20260518_223001.png
```

---

# 🪵 Logging System

The framework uses:

- SLF4J
- Logback
- MDC Thread Context Logging

## Logging Features

- Console Logging
- Rolling File Logging
- Thread Identification
- Browser Tracking
- Daily Log Rotation

---

# 📁 Log Storage

```text
logs/
├── automation.log
└── archived/
```

---

# 🧩 Core Framework Components

| Component | Responsibility |
|---|---|
| `ConfigManager` | Configuration handling |
| `DriverFactory` | Thread-safe driver lifecycle |
| `BrowserManager` | Browser creation |
| `BasePage` | Common Selenium actions |
| `RegisterPage` | Registration page interactions |
| `ExtentManager` | Report initialization |
| `ExtentLogger` | Reporting logs |
| `ScreenshotManager` | Screenshot utility |
| `BaseTest` | Test setup & teardown |
| `ExtentTestListener` | Test listeners & reporting |

---

# 🧱 Design Patterns Used

| Pattern | Usage |
|---|---|
| Page Object Model | Page abstraction |
| Factory Pattern | Driver creation |
| Singleton Pattern | Report management |
| ThreadLocal Pattern | Parallel execution |
| Utility Pattern | Reusable utilities |

---

# 🧪 Sample Test Scenario

```java
@Test(dataProvider = "registrationData")
public void testRegistration(
        String firstName,
        String lastName,
        String gender,
        String company,
        String password,
        String confirmPassword) {

    RegisterPage registerPage = new RegisterPage();

    registerPage.open();

    registerPage.selectGender(gender);

    registerPage.fillForm(
            firstName,
            lastName,
            generateEmail(),
            company,
            password,
            confirmPassword);

    registerPage.submit();

    Assert.assertTrue(
            registerPage.isRegistrationSuccessful());
}
```

---

# 🛡️ Error Handling

The framework uses centralized custom exception handling through:

```java
FrameworkException
```

## Advantages

- Cleaner stack traces
- Better debugging
- Consistent failure handling
- Improved maintainability

---

# 📌 Enterprise-Level Capabilities

- Centralized configuration
- Dynamic browser execution
- Clean modular architecture
- Parallel scalability
- Failure screenshot support
- Structured logging
- CI/CD ready execution
- Extensible framework design

---

# 🔮 Future Enhancements

- Jenkins CI/CD Integration
- Docker Execution
- Selenium Grid Support
- Allure Reports
- Retry Analyzer
- REST API Integration
- Database Validation
- BrowserStack / SauceLabs Support
- AI-Based Self-Healing Locators

---

# 👨‍💻 Author

## Amal

QA Automation Engineer

---

# ⭐ Support

If you found this framework useful, consider giving the repository a ⭐ on GitHub.
