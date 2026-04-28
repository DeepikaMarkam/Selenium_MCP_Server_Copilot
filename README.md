# Selenium MCP Server - SauceDemo Test Suite

Comprehensive automated test suite for SauceDemo application using Selenium WebDriver and JUnit 4.

## 📋 Test Cases Overview

### Positive Tests (6 test cases)
- ✅ Successful Login
- ✅ Add Item to Cart
- ✅ Verify Item in Cart
- ✅ Complete Checkout Process
- ✅ End-to-End Purchase Workflow
- ✅ Multiple Items Checkout

### Negative Tests (12 test cases)
- ❌ Invalid Login Credentials
- ❌ Invalid Password with Valid Username
- ❌ Unauthorized Cart Access
- ❌ Empty Checkout Form Submission
- ❌ Missing Last Name
- ❌ Missing Postal Code
- ❌ Empty Username Field
- ❌ Empty Password Field
- ❌ Unauthorized Checkout Access
- ❌ Special Characters in Name Fields
- ❌ Case Sensitive Login
- ❌ Numeric Values in Name Fields

**Total: 18 Test Cases**

---

## 🚀 Quick Start

### Prerequisites
- Java 11 or higher
- Maven 3.6+
- Chrome browser installed

### Installation

1. **Clone or navigate to the project:**
```bash
cd D:\MYLEARNINGPROJECT\JAVASELENIUM\Selenium_MCP_Server_Copilot
```

2. **Install dependencies:**
```bash
mvn clean install
```

3. **Run all tests:**
```bash
mvn test
```

---

## 📝 Running Tests

### Run All Tests
```bash
mvn test
```

### Run Only Positive Tests
```bash
mvn test -Dtest=SauceDemoPositiveTests
```

### Run Only Negative Tests
```bash
mvn test -Dtest=SauceDemoNegativeTests
```

### Run Specific Test
```bash
mvn test -Dtest=SauceDemoPositiveTests#testSuccessfulLogin
```

### Run with Detailed Output
```bash
mvn test -DargLine="-Xmx1024m" -X
```

---

## 📂 Project Structure

```
Selenium_MCP_Server_Copilot/
├── pom.xml                                 (Maven configuration)
├── README.md                               (This file)
├── TEST_DOCUMENTATION.md                   (Detailed test documentation)
├── src/
│   ├── main/
│   │   └── java/org/testingcart/
│   │       └── App.java
│   └── test/
│       └── java/org/testingcart/
│           ├── BaseTest.java               (Common test setup)
│           ├── SauceDemoPageHelper.java    (Page Object Helper)
│           ├── SauceDemoPositiveTests.java (Positive test cases)
│           └── SauceDemoNegativeTests.java (Negative test cases)
└── target/
    └── surefire-reports/                   (Test reports)
```

---

## 🛠️ Technologies Used

- **Selenium WebDriver 4.15.0** - Web automation
- **JUnit 4.13.2** - Unit testing framework
- **WebDriverManager 5.6.3** - Automatic driver management
- **Maven 3.6+** - Build automation

---

## 📊 Test Architecture

### Base Test Class (BaseTest.java)
Provides:
- Chrome WebDriver initialization
- WebDriverWait setup (10 seconds timeout)
- Browser maximization
- Automatic cleanup

### Page Helper (SauceDemoPageHelper.java)
Implements Page Object pattern with methods for:
- User authentication
- Cart operations
- Checkout process
- Form validation
- Error message retrieval

### Test Classes
- **SauceDemoPositiveTests.java** - Happy path scenarios
- **SauceDemoNegativeTests.java** - Error handling and validation

---

## 🔐 Test Credentials

```
Application URL: https://www.saucedemo.com/

Valid Credentials:
- Username: standard_user
- Password: secret_sauce
```

---

## 📈 Test Execution Flow

```
1. Browser Launch & Navigation
   └── Chrome starts in maximized window
       └── Navigate to https://www.saucedemo.com/

2. Test Execution
   ├── Login (if required)
   ├── Perform test actions
   └── Assert expected results

3. Cleanup
   └── Close browser & release resources
```

---

## ✨ Key Features

✅ **Page Object Model** - Maintainable and scalable test code
✅ **Explicit Waits** - Reliable element interaction with WebDriverWait
✅ **Comprehensive Coverage** - 18 test cases covering happy and sad paths
✅ **Form Validation** - Tests all required field validations
✅ **Error Handling** - Proper exception handling with meaningful assertions
✅ **Authentication Testing** - Login, logout, unauthorized access
✅ **End-to-End Workflow** - Complete purchase journey testing
✅ **Independent Tests** - Tests run in any order without dependencies

---

## 📋 Test Details

For detailed information about each test case including:
- Test objectives
- Preconditions
- Step-by-step procedures
- Expected results
- Test data

Please refer to: **[TEST_DOCUMENTATION.md](TEST_DOCUMENTATION.md)**

---

## 🐛 Troubleshooting

### Tests not running
```bash
# Clean rebuild
mvn clean install

# Check Java version
java -version

# Verify Maven
mvn --version
```

### WebDriver issues
- WebDriverManager auto-manages Chrome driver
- Ensure Chrome browser is installed and up-to-date
- Clear target directory: `mvn clean`

### Test failures
- Check test reports in `target/surefire-reports/`
- Verify internet connectivity (tests access https://www.saucedemo.com/)
- Ensure no firewall blocking
- Try running single test: `mvn test -Dtest=SauceDemoPositiveTests#testSuccessfulLogin`

---

## 📊 Test Reports

After running tests, view reports:
```bash
# Open test report in browser (on Windows)
start target\surefire-reports\index.html

# Or check the XML report
cat target/surefire-reports/SauceDemoPositiveTests.txt
```

---

## 🎯 Test Coverage Summary

| Category | Test Cases | Status |
|----------|-----------|--------|
| Login Validation | 4 | ✅ Positive, ❌ Negative |
| Cart Operations | 2 | ✅ Positive, ❌ Negative |
| Checkout Form | 3 | ✅ Positive, ❌ Negative |
| Form Fields | 4 | ❌ Negative (Special chars, Numeric, etc.) |
| End-to-End | 1 | ✅ Positive |
| **Total** | **18** | **Complete** |

---

## 🔄 CI/CD Integration

To integrate with CI/CD pipeline, use:
```bash
mvn clean test -DfailIfNoTests=false
```

---

## 📝 Notes

- All tests use explicit waits (WebDriverWait) for reliability
- Tests are data-driven where applicable
- Each test is independent and can run in isolation
- Browser closes automatically after each test
- WebDriver logs are generated in target directory

---

## 🤝 Contributing

To add new test cases:

1. Create test method in appropriate class (Positive/Negative)
2. Follow naming convention: `test<Feature><Scenario>`
3. Add JavaDoc comments with test details
4. Use SauceDemoPageHelper for page interactions
5. Add assertions for expected results
6. Update TEST_DOCUMENTATION.md

---

## 📚 Additional Resources

- [Selenium Documentation](https://www.selenium.dev/)
- [JUnit Documentation](https://junit.org/junit4/)
- [SauceDemo Application](https://www.saucedemo.com/)

---

## 📄 License

This project is created for educational purposes.

---

**Last Updated:** April 27, 2026
**Test Suite Version:** 1.0
**Total Test Cases:** 18

