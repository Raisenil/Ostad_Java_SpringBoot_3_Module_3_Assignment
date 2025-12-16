# 📝 Assignment on Module 3

**Course:** Backend Web Development with Java & SpringBoot  
**Topic:** Console ATM Machine Simulator

## 📘 Project Overview

This project is a Java console application created as part of **Module 3** of the Backend Web Development with Java & SpringBoot Course.  
The goal of this assignment is to demonstrate proficiency in:

-   Implementing indefinite loops using `while(true)`
-   Creating menu-driven applications with `switch-case`
-   Applying decision-making with `if-else` statements
-   Validating user input and enforcing business rules
-   Managing program flow for continuous operation

## 📂 Files Included

-   `Main.java`
    -   Contains the complete ATM simulation program
    -   Implements main menu with 4 options
    -   Handles balance checking, deposits, and withdrawals
    -   Enforces transaction rules and validates inputs
    -   Manages program termination gracefully

## 📌 Program Requirements

The Java program implements:

1.  **Infinite Loop**: Uses `while(true)` to run indefinitely until user exits
2.  **Menu Navigation**: Implements `switch-case` for handling user choices
3.  **Balance Management**: Tracks account balance using double-precision variable
4.  **Input Validation**:
    - Checks for negative/zero amounts
    - Validates sufficient funds for withdrawals
    - Limits withdrawals to 100 taka per transaction
5.  **Transaction Processing**:
    - Check Balance: Displays current balance
    - Deposit Funds: Adds validated amount to balance
    - Withdraw Funds: Deducts validated amount from balance
    - Exit: Terminates program with goodbye message

## ▶️ How to Run the Program

1.  Open the project in **IntelliJ IDEA**

2.  Make sure **JDK 21** is selected

3.  Go to `Main.java`

4.  Click the **Run** button or use:

        Shift + F10

5.  Follow the on-screen menu prompts:
    - Enter **1** to check your balance
    - Enter **2** to deposit funds
    - Enter **3** to withdraw funds
    - Enter **4** to exit the ATM

## 🧠 Module 3 Learning Summary

In this module, we learned:

-   **Infinite Loops**: Using `while(true)` for applications that need to run continuously
-   **Switch-Case Statements**: Creating clean, readable menu-driven interfaces
-   **Conditional Logic**: Implementing business rules with `if-else` statements
-   **Input Validation**: Preventing invalid transactions through systematic checks
-   **Program Flow Control**: Managing state transitions in interactive applications
-   **Formatted Output**: Using `printf()` for professional currency display
-   **Graceful Termination**: Properly closing resources and ending programs

This project provided hands-on experience with control structures while simulating a real-world banking application scenario.

## 🚀 Author

**MD. Raisul Islam Niloy**