package com.example.model;

public abstract class Account {

    private final String accountNumber;
    private final String accountHolderName;
    protected double balance;

    public Account(String accountNumber, String accountHolderName, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (accountHolderName == null || accountHolderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        validatePositiveAmount(amount);
        balance += amount;
    }

    protected void validatePositiveAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
    }

    public abstract void withdraw(double amount);

    public abstract AccountType getAccountType();

    protected abstract String getExtraInfo();

    public String toDataString() {
        return String.join(";",
                getAccountType().name(),
                accountNumber,
                accountHolderName,
                String.valueOf(balance),
                getExtraInfo()
        );
    }

    @Override
    public String toString() {
        return String.format(
                "Account Type: %s%nAccount Number: %s%nAccount Holder: %s%nBalance: %.2f%n%s",
                getAccountType().name(),
                accountNumber,
                accountHolderName,
                balance,
                getExtraInfo()
        );
    }
}
