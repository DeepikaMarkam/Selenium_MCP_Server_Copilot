# 🚀 Quick TestNG Execution Guide

## Available testng.xml Files

| File | Purpose | Command |
|------|---------|---------|
| `testng.xml` | All tests (6 positive + 12 negative) | `mvn test` |
| `testng-positive.xml` | Only positive tests (6 tests) | `mvn test -Dsuites=testng-positive.xml` |
| `testng-negative.xml` | Only negative tests (12 tests) | `mvn test -Dsuites=testng-negative.xml` |
| `testng-parallel.xml` | All tests in parallel (3 threads) | `mvn test -Dsuites=testng-parallel.xml` |

---

## ⚡ Quick Start Commands

### Run All Tests (Default)
```bash
mvn test
```

### Run Only Positive Tests
```bash
mvn test -Dsuites=testng-positive.xml
```

### Run Only Negative Tests
```bash
mvn test -Dsuites=testng-negative.xml
```

### Run Tests in Parallel (Faster)
```bash
mvn test -Dsuites=testng-parallel.xml
```

### Clean and Run Tests
```bash
mvn clean test
```

### Run Specific Test Class
```bash
mvn test -Dtest=SauceDemoPositiveTests
```

### Run Specific Test Method
```bash
mvn test -Dtest=SauceDemoPositiveTests#testSuccessfulLogin
```

---

## 🔍 Running from IntelliJ IDE

### Option 1: Right-Click testng.xml
1. Find `testng.xml` in project root
2. Right-click → **Run 'testng.xml'**
3. Tests execute with live output

### Option 2: Right-Click Test Class
1. Find test class (e.g., `SauceDemoPositiveTests.java`)
2. Right-click → **Run 'SauceDemoPositiveTests'**

### Option 3: Right-Click Single Test Method
1. Open test class
2. Right-click on test method → **Run 'testMethodName()'**

### Option 4: Use Run Configuration
1. **Run** → **Run 'testng.xml'**
2. Or **Run** → **Debug 'testng.xml'**

---

## 📊 Test Execution Status

#### Positive Tests (testng-positive.xml)
```
✅ testSuccessfulLogin - User can login with valid credentials
✅ testAddBackpackToCart - Item can be added to cart
✅ testVerifyItemInCart - Item appears in cart
✅ testCompleteCheckoutProcess - Complete checkout works
✅ testEndToEndPurchaseWorkflow - Full purchase flow works
✅ testMultipleItemsCheckout - Multiple items in order
Total: 6 tests
```

#### Negative Tests (testng-negative.xml)
```
❌ testInvalidLoginCredentials - Rejects invalid login
❌ testInvalidPasswordLogin - Rejects wrong password
❌ testUnauthorizedCartAccess - Blocks unauthenticated cart access
❌ testEmptyCheckoutFormSubmission - Requires form fields
❌ testMissingLastNameCheckout - Requires last name
❌ testMissingPostalCodeCheckout - Requires postal code
❌ testEmptyUsernameLogin - Requires username
❌ testEmptyPasswordLogin - Requires password
❌ testUnauthorizedCheckoutAccess - Blocks unauthenticated checkout
❌ testSpecialCharactersInName - Handles special characters
❌ testCaseSensitiveLogin - Username is case-sensitive
❌ testNumericNamesCheckout - Accepts numeric names
Total: 12 tests
```

---

## 🎯 Common Usage Scenarios

### Development Time (Quick Test)
```bash
mvn test -Dtest=SauceDemoPositiveTests#testSuccessfulLogin
```
Time: ~5 seconds ⚡

### Feature Testing (Run Related Tests)
```bash
mvn test -Dsuites=testng-positive.xml
```
Time: ~30-60 seconds

### Before Commit (All Tests)
```bash
mvn clean test
```
Time: ~2-3 minutes

### CI/CD Pipeline (Parallel for Speed)
```bash
mvn test -Dsuites=testng-parallel.xml
```
Time: ~1-2 minutes

---

## 📋 Full Test Output Example

```
════════════════════════════════════════════════
🧪 Test Suite Started: Positive Test Cases
📅 Start Time: 2026-04-27 14:30:45
════════════════════════════════════════════════

▶️  Starting Test: SauceDemoPositiveTests.testSuccessfulLogin
   ⏰ Time: 2026-04-27 14:30:45
✅ PASSED: testSuccessfulLogin
   ⏱️  Duration: 2350 ms

▶️  Starting Test: SauceDemoPositiveTests.testAddBackpackToCart
   ⏰ Time: 2026-04-27 14:30:48
✅ PASSED: testAddBackpackToCart
   ⏱️  Duration: 1890 ms

════════════════════════════════════════════════
✅ Test Suite Finished: Positive Test Cases
📅 Finish Time: 2026-04-27 14:35:20
────────────────────────────────────────────────
✅ Passed Tests: 6
❌ Failed Tests: 0
⏭️  Skipped Tests: 0
────────────────────────────────────────────────
Total Duration: 14075 ms
════════════════════════════════════════════════
```

---

## 🆘 Troubleshooting

### Issue: "Tests not found"
```bash
# Solution: Rebuild project
mvn clean compile
```

### Issue: "WebDriver exception"
```bash
# Solution: WebDriverManager will auto-download driver
# Just run: mvn test
```

### Issue: "Chrome not found"
```bash
# Ensure Chrome is installed or specify ChromeDriver path
```

---

## 📚 More Information

- **Detailed Guide:** See `TESTNG_EXECUTION_GUIDE.md`
- **Test Documentation:** See `TEST_DOCUMENTATION.md`
- **Project README:** See `README.md`

---

## 💡 Tips

✅ Use `testng-positive.xml` for quick feedback during development
✅ Use `testng.xml` for full regression testing
✅ Use `testng-parallel.xml` for faster CI/CD pipelines
✅ Check test reports in `target/surefire-reports/`

---

**Ready to run tests?** 🎉

```bash
cd D:\MYLEARNINGPROJECT\JAVASELENIUM\Selenium_MCP_Server_Copilot
mvn test
```

---

**Test Suite Version:** 1.0
**Last Updated:** April 27, 2026

