# Mobile Automation Framework

A robust mobile automation testing framework for Android applications using Appium, Cucumber BDD, and TestNG.

## Overview

This project provides an end-to-end test automation solution for Android mobile applications, implementing the Page Object Model (POM) design pattern with Cucumber BDD for readable test scenarios.

## Tech Stack

- **Java** 11
- **Appium** 8.6.0 - Mobile automation framework
- **Selenium** 4.15.0 - WebDriver support
- **Cucumber** 7.18.0 - BDD framework for behavior-driven testing
- **TestNG** 7.8.0 - Test execution framework
- **Maven** - Build and dependency management

## Project Structure

```
Mobile Automation/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── automation/
│   │               ├── driver/
│   │               │   └── DriverManager.java
│   │               ├── pages/
│   │               │   ├── BasePage.java
│   │               │   ├── LoginPage.java
│   │               │   ├── ProductPage.java
│   │               │   ├── ProductDetailsPage.java
│   │               │   ├── CartPage.java
│   │               │   ├── CheckoutPage.java
│   │               │   └── MenuPage.java
│   │               ├── testdata/
│   │               │   └── TestDataSets.java
│   │               └── utils/
│   │                   └── DataProviderUtil.java
│   └── test/
│       ├── java/
│       │   ├── runners/
│       │   │   └── TestRunner.java
│       │   └── stepDefinitions/
│       │       ├── Hooks.java
│       │       ├── LoginStepDefinitions.java
│       │       ├── ProductStepDefinitions.java
│       │       └── CheckoutStepDefinitions.java
│       └── resources/
│           ├── features/
│           │   ├── Login.feature
│           │   ├── Product.feature
│           │   └── End2End.feature
│           ├── testng.xml
│           └── logback.xml
├── target/
├── pom.xml
└── README.md
```

## Prerequisites

Before running the tests, ensure you have the following installed:

1. **Java Development Kit (JDK)** 11 or higher
2. **Maven** 3.6+
3. **Android SDK**
4. **Appium Server** 2.0+
5. **Android Emulator** or physical Android device
6. **Node.js** (required for Appium)

## Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository-url>
cd "Mobile Automation"
```

### 2. Install Dependencies

```bash
mvn clean install
```

### 3. Configure Android Environment

Set up your Android SDK path in environment variables:

```bash
export ANDROID_HOME=/path/to/android/sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools
```

### 4. Start Appium Server

```bash
appium
```

The server should start on `http://127.0.0.1:4723/`

### 5. Start Android Emulator

```bash
# List available emulators
emulator -list-avds

# Start specific emulator
emulator -avd <emulator-name>
```

Or connect a physical Android device via USB with Developer Options enabled.

### 6. Update Device Configuration

Update the device capabilities in [DriverManager.java](src/main/java/com/automation/driver/DriverManager.java):

- `deviceName`: Your emulator/device name (e.g., "emulator-5554")
- `platformVersion`: Android version (e.g., "13")
- `appPackage`: Target app package name
- `appActivity`: App's launch activity

## Running Tests

### Run All Tests

```bash
mvn test
```

### Run Specific Test Tags

The framework supports test execution by tags:

```bash
# Run only login tests
mvn test -Dcucumber.filter.tags="@login"

# Run only product tests
mvn test -Dcucumber.filter.tags="@product"

# Run end-to-end tests
mvn test -Dcucumber.filter.tags="@e2e"

# Run regression suite
mvn test -Dcucumber.filter.tags="@regression"
```

### Run Using TestNG XML

```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

## Test Scenarios

### 1. Login Feature
- Successful login with valid credentials
- Test data-driven approach with multiple user credentials

### 2. Product Feature
- View product details
- Add products to cart
- Verify cart item count

### 3. End-to-End Feature
- Complete checkout flow as guest user
- Login requirement before checkout
- Shipping and payment information entry
- Order placement and confirmation

## Test Reports

After test execution, reports are generated in multiple formats:

- **HTML Report**: `target/cucumber-reports/html-report/`
- **JSON Report**: `target/json-report/Cucumber.json`
- **XML Report**: `target/xml-report/Cucumber.xml`
- **TestNG Report**: `target/surefire-reports/index.html`

## Page Object Model (POM)

The framework implements POM design pattern with the following pages:

- **BasePage**: Common page actions and utilities
- **LoginPage**: Login screen interactions
- **ProductPage**: Product listing page
- **ProductDetailsPage**: Individual product details
- **CartPage**: Shopping cart functionality
- **CheckoutPage**: Checkout and payment flow
- **MenuPage**: Navigation menu

## Configuration

### Appium Capabilities

Located in [DriverManager.java](src/main/java/com/automation/driver/DriverManager.java:13-22):

- Platform: Android
- Automation: UiAutomator2
- Implicit Wait: 10 seconds
- Command Timeout: 300 seconds

### Test Configuration

Update [TestRunner.java](src/test/java/runners/TestRunner.java:7-17) to modify:

- Feature file location
- Step definition packages
- Report plugins
- Test tags