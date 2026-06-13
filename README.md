# Text Processor - JUnit Testing Demonstration

This is a **demonstration project** for learning and testing **JUnit 5** with Maven.

## Project Overview

This project showcases how to:
- Write unit tests using JUnit 5 (Jupiter)
- Use Maven for dependency management and test execution
- Set up GitHub Actions for automated CI/CD testing
- Follow Java naming conventions and best practices

## Project Structure

```
src/
├── main/java/
│   ├── Main.java           # Entry point
│   ├── TextProcessor.java  # Core text processing logic
│   └── Topic.java          # Topic model class
└── test/java/
    └── TextProcessorTest.java  # JUnit 5 test cases
```

## Technologies

- **Java 11**
- **JUnit 5** (Jupiter)
- **Maven 3.6+**

## Getting Started

### Prerequisites
- Java 11 or higher
- Maven 3.6.0 or higher

### Running Tests Locally

```bash
cd untitled
mvn clean test
```

### Run Specific Test
```bash
mvn test -Dtest=TextProcessorTest#testHappyPath
```

## Test Coverage

The `TextProcessorTest` class includes:
- ✅ Happy path test with normal input
- ✅ Edge case: empty and whitespace input
- ✅ Edge case: null input handling
- ✅ Edge case: punctuation and case insensitivity

## CI/CD Pipeline

This project uses **GitHub Actions** to automatically run tests on every push and pull request. View the workflow status in the **Actions** tab.

### Workflow Details
- Triggers on push to `main`, `master`, and `develop` branches
- Runs on Ubuntu latest with JDK 11
- Uploads test results as artifacts

## Author Notes

This is a demonstration project created to understand:
- Unit testing with JUnit 5
- Maven project structure
- GitHub Actions for CI/CD automation
- Java best practices (naming conventions, defensive programming)
