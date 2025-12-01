package com.example.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private final LocalDateTime dateTime;
    private final String accountNumber;
    private final TransactionType type;
    private final double amount;
    private final String note;

    public Transaction(LocalDateTime dateTime,
                       String accountNumber,
                       TransactionType type,
                       double amount,
                       String note) {
        if (dateTime == null) {
            throw new IllegalArgumentException("Date/time cannot be null.");
        }
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive.");
        }
        this.dateTime = dateTime;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.note = note == null ? "" : note;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getNote() {
        return note;
    }

    public String toDataString() {
        return String.join(";",
                dateTime.format(FORMATTER),
                accountNumber,
                type.name(),
                String.valueOf(amount),
                note.replace(";", ",")
        );
    }

    public static Transaction fromDataString(String line) {
        String[] parts = line.split(";", 5);
        if (parts.length < 4) {
            throw new IllegalArgumentException("Invalid transaction line: " + line);
        }
        LocalDateTime dt = LocalDateTime.parse(parts[0], FORMATTER);
        String acc = parts[1];
        TransactionType type = TransactionType.valueOf(parts[2]);
        double amount = Double.parseDouble(parts[3]);
        String note = parts.length >= 5 ? parts[4] : "";
        return new Transaction(dt, acc, type, amount, note);
    }

    @Override
    public String toString() {
        return String.format(
                "[%s] %s %s %.2f  Note: %s",
                dateTime.format(FORMATTER),
                accountNumber,
                type.name(),
                amount,
                note
        );
    }
}
