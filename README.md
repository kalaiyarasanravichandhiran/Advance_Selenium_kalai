 # Selenium Automation Framework – Demo Web Shop

## 📌 Project Overview
A Selenium WebDriver automation framework built from scratch using Java,
TestNG, and Maven for a live e-commerce web application (Demo Web Shop).
This self-initiated project simulates real-world QA automation workflows
including POM design, data-driven testing, CI/CD integration, and
cross-browser execution.

## 🛠️ Tech Stack
| Tool              | Purpose                        |
|-------------------|--------------------------------|
| Java              | Programming Language           |
| Selenium WebDriver| Browser Automation             |
| TestNG            | Test Framework                 |
| Maven             | Build Management               |
| Jenkins           | CI/CD Integration              |
| Apache POI        | Data-Driven Testing (Excel)    |
| GitHub            | Version Control                |
| Chrome/Firefox/Edge | Cross-Browser Testing        |
| Eclipse           | IDE                            |

## 📁 Project Structure
Advance_Selenium_kalai/
│
└── Com.DemoWebshop_kalai/
│
├── src/
│   ├── main/java/Com/
│   │   ├── DemoWebShop_GenericUtility/
│   │   │   ├── BaseTest.java
│   │   │   ├── FileUtility.java
│   │   │   ├── FrameWorkConstants.java
│   │   │   ├── ListenersUtility.java
│   │   │   ├── WebDriverUtility.java
│   │   │   └── javaUtility.java
│   │   │
│   │   └── DemoWebShop_POM/
│   │       ├── Add_New_Address.java
│   │       ├── Address_page.java
│   │       ├── Home_Page.java
│   │       ├── Login_Page.java
│   │       └── Wecome_Page.java
│   │
│   └── test/java/Com/DemoWebshop/
│       ├── TC_001_Verify_user_is_able_t...
│       └── TC_002_Verify_user_is_able_t...
│
├── resources/Test/
│   ├── AdvanceseleniumExcel.xlsx
│   └── commonDataN2.properties
│
├── Screenshots/
├── test-output/
│   ├── Default suite/
│   │   ├── Default test.html
│   │   └── Default test.xml
│   └── junitreports/
│
├── AddAddress.xml
├── DeleteAddress.xml
└── pom.xml

## ✅ Test Scenarios Covered
| Test Case | Description |
|---|---|
| TC_001 | Verify user is able to Login |
| TC_002 | Verify user is able to perform Add Address |
| TC_003 | Verify user is able to perform Delete Address |

## 🔑 Key Features

### 1. Page Object Model (POM)
Separate classes created for each page:
- Login_Page.java — login page elements and actions
- Home_Page.java — home page elements and actions
- Wecome_Page.java — welcome page elements and actions
- Address_page.java — address page elements and actions
- Add_New_Address.java — add address page elements and actions

### 2. Generic Utility Classes
- BaseTest.java — browser setup and teardown
- WebDriverUtility.java — reusable WebDriver methods
- FileUtility.java — Excel and properties file reading
- FrameWorkConstants.java — constant values used across framework
- ListenersUtility.java — TestNG listeners for reporting
- javaUtility.java — reusable Java utility methods

### 3. Data-Driven Testing
- AdvanceseleniumExcel.xlsx — test data for Add Address scenarios
- commonDataN2.properties — login credentials and common config data
- Apache POI used to read Excel data eliminating all hardcoded values

### 4. TestNG Suite Configuration
- AddAddress.xml — TestNG suite for Add Address test execution
- DeleteAddress.xml — TestNG suite for Delete Address test execution

### 5. Test Reporting
- TestNG HTML reports generated automatically after every run
- Location: test-output/Default suite/Default test.html
- JUnit reports available in test-output/junitreports/
- Screenshots captured for test evidence

### 6. CI/CD Integration
- Jenkins configured to trigger automated tests on code changes
- Simulates real-world CI/CD pipeline with continuous regression feedback

### 7. Cross-Browser Testing
- Validated on Chrome, Firefox, and Edge browsers

## ▶️ How to Run

### Prerequisites
- Java JDK 8 or above installed
- Maven installed
- Eclipse IDE installed
- Chrome / Firefox / Edge browser installed

### Steps to Run

**1. Clone the repository**
git clone https://github.com/kalaiyarasanravichandhiran/Advance_Selenium_kalai

**2. Import project in Eclipse**
- Open Eclipse
- File → Import → Maven → Existing Maven Projects
- Browse to cloned folder → Finish

**3. Run via TestNG Suite**
- Right click AddAddress.xml → Run As → TestNG Suite
- Right click DeleteAddress.xml → Run As → TestNG Suite

**4. Run via Maven**
mvn clean test

**5. View Test Reports**
- Navigate to test-output folder
- Open Default test.html in browser

## 📸 Screenshots
Automated screenshots are saved in the Screenshots/ folder
during test execution for evidence and debugging.

## 👤 Author
**Kalaiyarasan Ravichandhiran**
QA Automation Engineer
📧 kalaiyarasanravichandiran@gmail.com
🔗 linkedin.com/in/kalaiyarasanravichandiran
🐙 github.com/kalaiyarasanravichandhiran
