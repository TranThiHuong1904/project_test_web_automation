Automation Test Project (Java – Selenium – TestNG)
GitHub: https://github.com/TranThiHuong1904/project_test_web_automation.git

# Automation Test Web Project – PHPTravels

## Project Overview

This project is an **Automation Testing Framework** built to test the **Login and Dashboard features** of the PHPTravels demo website:

> [https://www.phptravels.net](https://www.phptravels.net)

The framework is designed following **industry best practices** and is suitable for:

* Real-world automation projects
* Automation Tester CV / Portfolio
* Technical interviews (Samsung, FPT, Global companies)

---

## Technologies & Tools

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Test Framework:** TestNG
* **Build Tool:** Maven
* **Design Pattern:** Page Object Model (POM)
* **Data-Driven Testing:** Excel (Apache POI)
* **Browser:** Google Chrome
* **IDE:** IntelliJ IDEA

---

## 📂 Project Structure

```
project-test-web
│
├── src/test/java
│   ├── core
│   │   ├── BasePage.java        # Common WebDriver actions
│   │   ├── BaseTest_Chrome.java # Browser setup & teardown
│   │   └── ExcelUtils.java      # Read test data from Excel
│   │
│   ├── pages
│   │   └── Step.java            # Page actions & business keywords
│   │
│   └── tests
│       └── Run_TestScript.java  # Test cases implementation
│
├── src/test/resources
│   └── data
│       └── Excel_test.xlsx      # Test data file
│
├── pom.xml                      # Maven dependencies
├── testng.xml                   # TestNG suite configuration
└── README.md
```

---

## Testing Approaches Used

### 1️⃣ Page Object Model (POM)

* Separates **test logic** and **UI locators**
* Improves maintainability and reusability
* Easy to scale when application grows

### 2️⃣ BasePage & Keyword-Driven Style

* Common actions are centralized:

    * clickElement()
    * inputText()
    * waitForElement()
    * verifyText()
* Test cases become **clean, readable, and business-focused**

### 3️⃣ Data-Driven Testing (Excel + TestNG)

* Test data is stored externally in Excel
* One test case can run multiple times with different data
* Easy to add new scenarios without modifying code

Example Excel:

| username                                          | password |
| ------------------------------------------------- | -------- |
| [user@phptravels.com](mailto:user@phptravels.com) | demouser |
| [user@phptravels.com](mailto:user@phptravels.com) | 111      |

### 4️⃣ TestNG DataProvider

* Automatically feeds Excel data into test cases
* Supports multiple test scenarios:

    * Login success
    * Login failure
    * Invalid password

### 5️⃣ Explicit Wait (WebDriverWait)

* Avoids flaky tests
* Handles dynamic elements (popup disappears after 2s)

---

## Test Scenarios Covered

* Login with valid credentials
* Login with invalid password
* Verify "Invalid Login" popup
* Verify Dashboard widgets:

    * Wallet Balance
    * Total Bookings
    * Pending Invoices
* Logout successfully
* Verify Login & Signup appear after logout

---

## Key Advantages of This Framework

✔ Clean and scalable architecture
✔ Easy maintenance and extension
✔ Data-driven & reusable test cases
✔ Real-world Selenium + TestNG usage
✔ Ready for CI/CD integration (Jenkins)
✔ Suitable for professional Automation Tester portfolio

---

## How to Run the Project

1. Clone the repository
2. Import into IntelliJ IDEA
3. Update ChromeDriver path if needed
4. Run:

    * `testng.xml` **OR**
    * `Run_TestScript.java`

---

## Future Improvements

* Add Allure / Extent Report
* Integrate with Jenkins CI
* Screenshot capture on failure
* Parallel execution with TestNG
* Cross-browser testing

---

## Author

**Huong Tran**
Automation Tester | Selenium | Java | TestNG | Appium

