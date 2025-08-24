# Product Store Automation Tests

## 📌 Overview
This project is an automated test suite for the [Demoblaze Product Store](https://www.demoblaze.com/index.html) demo website.  
It is built using **Java**, **Selenium WebDriver**, and **TestNG**, following the **Page Object Model (POM)** design pattern.

The main goals:
- Automate login functionality
- Automate contact form submission
- Automate purchase flow including SweetAlert validation
- Provide reusable Page Objects and Test Data

---

## ⚙️ Tech Stack
- **Java 17+**
- **Maven** (for dependency management)
- **Selenium WebDriver**
- **TestNG** (for test execution & assertions)
- **PageFactory** (for element initialization)

---

## 📂 Project Structure


productStore/
│
├── HomePageClass.java # Page Object class with web elements & methods
├── BaseTestClass.java # Base test setup & teardown (WebDriver init/quit)
├── HomaPageClassLogTest.java # Test class with multiple TestNG test cases
├── TestData.java # DataProvider class with test input data
---

## 🚀 How to Run Tests

1. **Clone the repository**  
   ```bash
   git clone https://github.com/your-username/productStoreAutomation.git
   cd productStoreAutomation


✅ Test Scenarios

Login Test

Opens login modal

Inputs username & password

Submits and closes modal

Contact Form Test

Opens contact modal

Enters email, name, and message

Submits and accepts JavaScript alert

Purchase Flow Test

Opens first product section

Validates product image, header, and description

Adds product to cart

Fills order form (Name, Country, City, Card, Month, Year)

Confirms purchase

Validates Sweet Alert (popup message)
📷 Example Output

Sweet Alert pop-up after successful purchase:
"Thank you for your purchase!"

🛠️ Improvements

Add more products & categories test coverage

Implement cross-browser testing

Integrate with Jenkins for CI/CD pipeline

Extend DataProvider for negative test cases

👤 Author

Your Name
📧 your.email@example.com
