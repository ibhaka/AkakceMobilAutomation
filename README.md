# 📱 Akakçe Mobile Test Automation Project


<img width="1263" height="802" alt="Ekran Resmi 2026-03-02 11 07 33" src="https://github.com/user-attachments/assets/8cb55dc2-1611-4231-99aa-c369fc9df334" />


## 📌 Project Overview

This project contains automated mobile test scenarios for the **Akakçe Android application** using the following technologies:

- Java
- Appium
- Cucumber (BDD)
- TestNG
- Maven
- Allure Report

The purpose of this project is to automate a real end-to-end user flow and validate critical functionality on the mobile application.

---

# 🧪 Automated Test Scenario

## 🔹 Mobile User Flow

1. User opens the Akakçe mobile application.
2. User continues with the **"Continue Without Login"** option (if login is requested).
3. User types **"Laptop"** into the search bar and performs a search.
4. User clicks on the **Filter** button.
5. User selects the **"4K"** filter option.
6. User clicks on the **View Products** button.
7. User selects **Sort by Highest Price**.
8. User clicks on the **10th product** in the results list.
9. User clicks on the **Go To Product** button.
10. User verifies that the **"Go To Seller"** button is displayed on the Product Detail screen.

---


### Folder Descriptions

- `pages/` → Page Object Model classes  
- `stepdefinitions/` → Cucumber step implementations  
- `runners/` → Test runner classes  
- `hooks/` → Setup and teardown logic  
- `features/` → Gherkin feature files  

---

# ⚙️ Technologies Used

| Tool       | Purpose                     |
|------------|-----------------------------|
| Appium     | Mobile automation           |
| Selenium   | UI interaction              |
| Cucumber   | BDD framework               |
| TestNG     | Test execution              |
| Maven      | Dependency management       |
| Allure     | Test reporting              |

---
