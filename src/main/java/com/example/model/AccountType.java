package com.example.model;

public enum AccountType {
    SAVINGS,
    CHECKING;

    public static AccountType fromString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Account type is required.");
        }
        switch (value.toUpperCase()) {
            case "SAVINGS":
                return SAVINGS;
            case "CHECKING":
                return CHECKING;
            default:
                throw new IllegalArgumentException("Unknown account type: " + value);
        }
    }
}
