package com.example.model;

public class SavingsAccount extends Account {

    private final double interestRate; // e.g. 0.02 means 2%

    public SavingsAccount(String accountNumber,
                          String accountHolderName,
                          double initialBalance,
                          double interestRate) {
        super(accountNumber, accountHolderName, initialBalance);
        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative.");
        }
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public void withdraw(double amount) {
        validatePositiveAmount(amount);
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds for savings account.");
        }
        balance -= amount;
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.SAVINGS;
    }

    @Override
    protected String getExtraInfo() {
        return "Interest Rate: " + (interestRate * 100.0) + "%";
    }

    public String getRawExtra() {
        return String.valueOf(interestRate);
    }
}
