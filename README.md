# End-to-End Tests for SauceDemo - Selenium Java + Maven

## 📋 Project Description
Automated E2E tests for the online store [SauceDemo](https://www.saucedemo.com/) using Selenium WebDriver, Java 11, and JUnit 5.

## ✅ Test Scenarios

### 1. Positive Login/Logout
- Successful login with valid credentials
- Verification of product catalog availability
- Logout via hamburger menu

### 2. Negative Login
- Attempt to login with locked-out user (`locked_out_user`)
- Verification of error message display
- Remain on login form

### 3. Adding Products to Cart
- Add the cheapest product
- Add the most expensive product
- Verify cart badge (should be 2)
- Verify product names and prices in cart

### 4. Removing Product from Cart
- Remove product from cart
- Verify badge and item count updates

### 5. Complete Checkout Flow
- Add product to cart
- Proceed to checkout
- Fill in personal information
- Confirm purchase

## 🏗️ Project Structure
```
e2e-tests/
├── pom.xml # Maven configuration
├── README.md # Documentation
├── .gitignore # Git ignore file
├── src/
│ ├── main/java/pages/ # Page Object Model
│ │ ├── LoginPage.java
│ │ ├── InventoryPage.java
│ │ ├── CartPage.java
│ │ └── CheckoutPage.java
│ └── test/java/tests/ # Test classes
│ ├── BaseTest.java
│ ├── LoginPositiveTest.java
│ ├── LoginNegativeTest.java
│ ├── CartAddItemsTest.java
│ ├── CartRemoveItemTest.java
│ └── CheckoutFullFlowTest.java
```
## 🔧 Prerequisites
- **Java JDK** 11 or higher
- **Maven** 3.6 or higher
- **Google Chrome** (managed automatically via WebDriverManager)

## 🚀 Installation

1. **Clone the repository:**
git clone <repository-url>
cd e2e-tests

2. **Install dependencies:**
mvn clean install

## ▶️ Running Tests

### Run all tests
mvn test

## 📊 Test Reports
After running tests, reports are saved in:
- `target/surefire-reports/` - JUnit text and XML reports
- Console output shows detailed step-by-step execution

## 🛠️ Technology Stack
- **Java** 11+
- **Selenium WebDriver** 4.15.0
- **JUnit 5** 5.10.0
- **Maven** 3.x
- **WebDriverManager** 5.6.2 (automatic driver management)

## 🏛️ Page Object Model
This project uses the Page Object Model pattern for:
- **Better code maintainability** - UI changes only require updating Page Objects
- **Code reusability** - Page Object methods can be used across multiple tests
- **Easy maintenance** - Clear separation between test logic and UI interaction logic

## 🧪 Valid SauceDemo Users
- `standard_user` / `secret_sauce` - standard user
- `locked_out_user` / `secret_sauce` - locked out user
- `problem_user` / `secret_sauce` - user with UI issues
- `performance_glitch_user` / `secret_sauce` - user with performance delays
