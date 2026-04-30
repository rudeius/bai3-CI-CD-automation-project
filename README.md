# Bài 3: CI/CD Automation

This is a Maven project demonstrating CI/CD automation using GitHub Actions with SLF4J/Logback logging and JUnit tests.

## Project Structure

```
bai3/
├── .github/workflows/        # GitHub Actions workflows
│   └── ci.yml               # CI/CD pipeline configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── com/example/
│   │   │   │   ├── Calculator.java    # Main calculator class
│   │   │   │   └── Main.java          # Entry point
│   │   └── resources/
│   │       └── logback.xml            # Logging configuration
│   └── test/
│       └── java/
│           └── com/example/
│               └── CalculatorTest.java # Unit tests
├── pom.xml                   # Maven configuration
├── .gitignore               # Git ignore rules
└── README.md                # This file
```

## Dependencies

- **SLF4J**: Logging facade
- **Logback**: Logging implementation
- **JUnit 4**: Unit testing framework

## Building the Project

### Build with Maven
```bash
mvn clean package
```

### Run Tests
```bash
mvn test
```

### Run the Application
```bash
java -cp target/bai3-1.0-SNAPSHOT.jar com.example.Main
```

## GitHub Actions CI/CD

The project includes an automated CI/CD pipeline that:

1. **Triggers on Push & Pull Request**: Automatically runs when code is pushed or PRs are created
2. **Builds the project**: Compiles code and resolves dependencies with Maven
3. **Runs tests**: Executes all unit tests
4. **Uploads artifacts**: Stores the built JAR file as an artifact
5. **Generates reports**: Creates test reports

To use this workflow:

1. Push the project to GitHub
2. The workflow will automatically trigger
3. Check the "Actions" tab in your GitHub repository to see the build status
4. View logs to debug any issues

## Sample Classes

### Calculator.java
A simple calculator class with methods:
- `add(int a, int b)`
- `subtract(int a, int b)`
- `multiply(int a, int b)`
- `divide(int a, int b)`

All methods include SLF4J logging at the DEBUG level.

### CalculatorTest.java
Comprehensive unit tests covering:
- Basic arithmetic operations
- Edge cases (negative numbers, zero)
- Error handling (division by zero)
- Complex calculations

## Logging

Logs are configured via `logback.xml` and output to:
- **Console**: Real-time output with colored formatting
- **File**: Persistent logs in `logs/application.log`

Use `LOG.debug()`, `LOG.info()`, `LOG.warn()`, `LOG.error()` for different log levels.

## Next Steps

1. Clone this repository: `git clone <repo-url>`
2. Navigate to the project: `cd bai3`
3. Build and test: `mvn clean package`
4. Check GitHub Actions for CI/CD status
5. Customize the code and tests as needed

---

**Author**: Student Assignment  
**Java Version**: 17  
**Maven Version**: 3.8+

