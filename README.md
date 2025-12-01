# 💳 Bank Management System (Java + JavaFX)

A small **bank management system** built with **Java, JavaFX, OOP, File I/O**, and a **layered architecture** (model / service / view).  
This project is designed as an **interview portfolio piece** to demonstrate clean code, domain modeling, and basic desktop UI design.

---

## 🧾 Project Overview 

**English**

This project simulates a simple banking system where users can:

- Create different types of accounts (Savings / Checking)
- Deposit and withdraw money
- View all accounts and sort them
- View transaction history
- Persist data to local text files

The application uses **JavaFX** for the user interface and follows a **layered architecture**:
- `model` for domain entities
- `service` for business logic and persistence
- `view` for JavaFX screens
- `App` as the JavaFX entry point

---

## ✨ Features

- ✅ **Two account types**  
  - `SavingsAccount` with interest rate  
  - `CheckingAccount` with overdraft limit  

- 💰 **Transactions**
  - Deposit / Withdraw
  - Validation for negative amounts, insufficient funds, overdraft limit

- 📂 **File persistence (File I/O)**
  - `accounts.txt` stores all accounts
  - `transactions.txt` stores full transaction history
  - Data is loaded at startup and saved automatically after changes

- 📊 **Sorting & Overview**
  - View all accounts (unsorted)
  - Sort by account number
  - Sort by balance (high → low)
  - View transactions ordered by latest first

- 🧱 **Layered Architecture**
  - `model`: domain objects (`Account`, `SavingsAccount`, `CheckingAccount`, `Transaction`, etc.)
  - `service`: `Bank` as the core business service
  - `view`: three separate JavaFX view classes for each tab
  - `App`: composes everything

- 🎨 **Interview-friendly UI**
  - JavaFX Tab-based UI (Accounts / Transactions / Overview)
  - Clean layout with header, cards, and a large system output area

---

## 🏗️ Project Structure 

```text
src/main/java/com/example/
    App.java                     # JavaFX entry point

    model/
        Account.java
        SavingsAccount.java
        CheckingAccount.java
        Transaction.java
        AccountType.java
        TransactionType.java

    service/
        Bank.java                # Business logic + File I/O

    view/
        AccountsView.java        # Create account tab
        TransactionsView.java    # Deposit / Withdraw / Details tab
        OverviewView.java        # Account overview / sorting / transactions / save
