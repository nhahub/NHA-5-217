# Automated UI Testing for an E-Commerce Website
**Application Under Test:** Swag Labs by Sauce Labs, [https://www.saucedemo.com](https://www.saucedemo.com)

## 📌 Project Overview

### Objective

To test the main user journeys of the Swag Labs e-commerce website through structured manual testing and bug reporting, then automate them with a clean, maintainable, reusable UI test suite built with Selenium WebDriver, Java and the Page Object Model.

### Description

This project covers the full testing cycle for essential e-commerce user journeys on Swag Labs (saucedemo.com), a public demo web shop, to verify that the website's core functionalities work as expected.

The team follows a structured testing approach. It starts with manual test case design and execution (246 test cases), followed by bug reporting (42 bugs reported). The test cases are then converted into automated UI tests using Selenium WebDriver, Java and TestNG. The automation suite uses appropriate assertions and explicit waits to improve test reliability.

The project also applies the Page Object Model (POM) design pattern to separate page-specific elements and actions from test logic, improving code organization, maintainability, and reusability. Page elements are located through stable `data-test` attributes with CSS selectors instead of XPath, so the locators survive layout and styling changes.

## 🎯 Scope of Testing

The project covers the following main user journeys:

| Journey | Description |
| --- | --- |
| Login | Verify login functionality using valid and invalid credentials. |
| Product Listing and Sorting (All Items) | Verify that users can browse products, sort them, and view product details. |
| Shopping Cart | Verify that users can add products to the cart and validate cart details. |
| Checkout | Verify the checkout process and validate relevant order information. |
| Logout, Reset App State and Sidebar Menu | Verify the side menu options, logout behavior, and resetting the application state. |
| About | Verify the About page link from the side menu. |

## 🛠️ Tech Stack

- Java
- Maven
- Selenium WebDriver (Selenium 4)
- TestNG, with `@DataProvider` and JSON test data
- Page Object Model (POM), with locators built on `data-test` attributes (CSS selectors, no XPath)
- Allure reporting


## ✅ Test Results

34 executions (23 test methods), all passed.

![Allure report](Allure-report.png.jpg)

## 👥 Team Members

- Mina Adly Basta Mikhail
- Michael Adel Bashout Bakhit
- Wessam Hassan Fathy Abdulmoeam
- Hady Mohamed Ibrahim Ibrahim
- Amr Abdelhamid Mohammed


## 📄 Documentation

- [Test Plan](https://github.com/nhahub/NHA-5-217/blob/main/Test_Plan_Swag_Labs_Team2-Final.docx) (docx in this repo)
- [Test Cases (live Google Sheet)](https://docs.google.com/spreadsheets/d/1N-X2FGTkKeE2aqmMbla5T5H-TtUThbN48hM-mYkCjWA/edit?usp=sharing) and [exported file](https://github.com/nhahub/NHA-5-217/blob/main/Test_Cases_Swag_Labs_updated-Final%20.xlsx) (xlsx in this repo)
- [Bug Report (live Google Sheet)](https://docs.google.com/spreadsheets/d/1cM4jJqG_eadTRACS49076Zr0-Z8q0ploJBFlOhGyR2o/edit?usp=sharing) and [exported file](https://github.com/nhahub/NHA-5-217/blob/main/Bug_Report_Swag_Labs_updated_Final.xlsx) (xlsx in this repo)
- [Test Summary Report](https://github.com/nhahub/NHA-5-217/blob/main/Swag-Labs-Test-Summary-Report-team2-final.pdf) (PDF in this repo)
- [SRS](https://github.com/nhahub/NHA-5-217/blob/main/SRS-Software%20Requirements%20Specification..docx) (docx in this repo)
- [Infographic](https://github.com/nhahub/NHA-5-217/blob/main/Infographic-Team2-Final.jpg) (jpg in this repo)
- [Presentation](https://intrast-my.sharepoint.com/:p:/g/personal/we_has1020070_intrast_com_eg/IQCZQCukyBz9Roi84B8a1NZvAfC2XrL2h1vdZb42tZ-M_Pg?e=XWKLge

