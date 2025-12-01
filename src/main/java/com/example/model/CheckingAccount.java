package com.example.model;

public class CheckingAccount extends Account {

    private final double overdraftLimit; // allowed negative balance (e.g. 500 means -500 max)

    public CheckingAccount(String accountNumber,
                           String accountHolderName,
                           double initialBalance,
                           double overdraftLimit) {
        super(accountNumber, accountHolderName, initialBalance);
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        }
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        validatePositiveAmount(amount);
        double newBalance = balance - amount;
        if (newBalance < -overdraftLimit) {
            throw new IllegalArgumentException("Withdrawal exceeds overdraft limit.");
        }
        balance = newBalance;
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.CHECKING;
    }

    @Override
    protected String getExtraInfo() {
        return "Overdraft Limit: " + overdraftLimit;
    }

    public String getRawExtra() {
        return String.valueOf(overdraftLimit);
    }
}
