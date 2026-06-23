# AGENTS.md - Quotem-V2 Test Automation Framework

## Project Overview
Quotem-V2 is a **Selenium-based test automation framework** using Java 25, TestNG 7.8.0, and Allure reporting (2.34.0). The project follows a modular architecture separating driver management, page objects, utilities, and test scripts.

**Key Technologies:**
- Selenium WebDriver 4.43.0 (Chrome/Edge)
- TestNG for test execution
- Allure for test reporting
- Log4j 2.25.1 for logging
- JavaFaker 1.0.2 for test data generation
- Gson 2.13.1 for JSON handling

---

## Architecture & Design Patterns

### 1. **WebDriver Factory Pattern**
**Location:** `src/main/java/Drivers/`

The framework uses a **factory pattern with ThreadLocal storage** for thread-safe, isolated WebDriver instances:

```
AbstractDriver (abstract base)
  ├── ChromeFactory extends AbstractDriver
  └── EdgeFactory extends AbstractDriver
```

**Critical Flows:**
- `WebDriverFactory.initDriver(String browser)` → routes to appropriate factory → creates driver → stores in ThreadLocal
- Driver cleanup: `WebDriverFactory.quitDriver()` retrieves and quits the ThreadLocal driver

**Key Pattern:** ThreadLocal prevents cross-test driver pollution in parallel execution. Always call `quitDriver()` in test cleanup.

---

### 2. **Utilities Organization**
**Location:** `src/main/java/Utils/`

- **WaitUtils.java** - Selenium wait conditions (visibility, clickability, presence, URL, title)
  - Uses 5-second default timeout
  - Wraps Selenium's ExpectedConditions
  - **Note:** Constructor requires initialization - driver passed via constructor
  
- **ElementsUtils.java** - Element interaction methods (in development - incomplete)
  - Template for common element operations
  
- **DataUtils.java** - Test data handling (in development)
  - Intended for data generation/management
  
- **Utilities.java** - Base class with WebDriver reference
  
- **LogUtils.java** - Logging wrapper (exists but not analyzed)

---

## Developer Workflows

### Build & Execution
```bash
# Compile via Maven (Java 25 target)
mvn clean compile

# Run tests with TestNG
mvn test

# Generate Allure reports (after test run)
allure serve target/allure-results
```

### Package Structure Requirements
- Java files must match package declaration (Drivers/, Utils/, pages/)
- Test files go in `src/test/java/`
- Page Object classes belong in `pages/` folder (currently empty)

---

## Critical Developer Patterns

### 1. **Browser Driver Initialization**
```java
// Always use WebDriverFactory for driver creation
WebDriver driver = WebDriverFactory.initDriver("chrome");  // or "edge"
// ... tests ...
WebDriverFactory.quitDriver();  // Must cleanup in @AfterMethod
```

**Why:** Ensures ThreadLocal cleanup and prevents driver leaks in parallel tests.

### 2. **Wait Conditions**
```java
// Create WaitUtils instance with WebDriver
WaitUtils waits = new WaitUtils(driver);
waits.waitForElementVisible(By.id("elementId"));
waits.WaitForElementClickable(By.xpath("//button"));
```

**Convention:** Methods use camelCase inconsistently (waitForElementVisible vs WaitForElementClickable) - follow existing pattern when extending.

### 3. **Browser Options**
Chrome and Edge factories disable notifications/popups and maximize window by default. Modify `ChromeFactory.options()` or `EdgeFactory.options()` to add environment-specific settings.

---

## Data Flow & Integration Points

```
WebDriverFactory
  ↓ (ThreadLocal storage)
Test Classes
  ├─→ ElementsUtils (element operations)
  ├─→ WaitUtils (explicit waits)
  ├─→ DataUtils (test data - future)
  └─→ Page Objects (future - pages/ folder)
  
External: Allure → @Step/@Epic/@Feature annotations
          Log4j → LogUtils wrapper
          JavaFaker → DataUtils for synthetic data
```

---

## Conventions & Anti-Patterns

### DO:
- Use factory pattern (`WebDriverFactory`) for all driver creation
- Store utility class instances as class fields, don't create new instances repeatedly
- Use `By` locators for all element operations
- Add explicit waits before interactions (don't rely on implicit waits)

### DON'T:
- Create WebDriver directly (`new ChromeDriver()`) - breaks ThreadLocal management
- Mix driver initialization across test classes
- Hardcode wait times - use WaitUtils instead
- Commit test failures to ThreadLocal (always cleanup)

---

## File Locations & Entry Points

| Purpose | Location | Status |
|---------|----------|--------|
| Driver Management | `Drivers/WebDriverFactory.java` | ✓ Complete |
| Chrome Setup | `Drivers/ChromeFactory.java` | ✓ Complete |
| Edge Setup | `Drivers/EdgeFactory.java` | ✓ Complete |
| Wait Operations | `Utils/WaitUtils.java` | ✓ Complete |
| Element Operations | `Utils/ElementsUtils.java` | In Progress |
| Test Data | `Utils/DataUtils.java` | In Progress |
| Page Objects | `pages/` | Empty (to be populated) |
| Tests | `src/test/java/` | Empty (to be populated) |
| Logging Config | `LogUtils.java` | Exists |

---

## Common Extension Points

When adding new features:

1. **New Page Object:** Create class in `pages/` folder with `@FindBy` annotations and methods following existing Utilities pattern
2. **New Wait Condition:** Add method to `WaitUtils.java` (follow naming convention)
3. **Parallel Test Support:** Already enabled via ThreadLocal - no additional setup needed
4. **New Browser:** Extend `AbstractDriver` in `Drivers/` folder, add case to `WebDriverFactory.getDriver()`

---

## Debugging & Troubleshooting

- **NullPointerException in WaitUtils:** Constructor may not properly initialize WebDriver - verify constructor receives driver
- **Driver not closing:** Check `@AfterMethod` calls `WebDriverFactory.quitDriver()`
- **Test isolation failures:** Verify ThreadLocal cleanup between tests
- **Allure reports missing:** Run `mvn clean test` then `allure serve`

---

## References
- **Selenium 4 Docs:** https://www.selenium.dev/documentation/
- **TestNG Guide:** https://testng.org/doc/documentation-main.html
- **Allure Reporting:** https://docs.qameta.io/allure/

