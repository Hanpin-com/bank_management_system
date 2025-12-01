package com.example.service;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

import com.example.model.Account;
import com.example.model.AccountType;
import com.example.model.CheckingAccount;
import com.example.model.SavingsAccount;
import com.example.model.Transaction;
import com.example.model.TransactionType;

public class Bank {

    private static final String ACCOUNTS_FILE = "accounts.txt";
    private static final String TRANSACTIONS_FILE = "transactions.txt";

    private final Map<String, Account> accounts = new HashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();

    public Bank() {
        loadAccountsFromFile();
        loadTransactionsFromFile();
    }

    public Account createAccount(String accountNumber,
                                 String holderName,
                                 AccountType type,
                                 double initialBalance,
                                 double extraValue) {
        if (accounts.containsKey(accountNumber)) {
            throw new IllegalArgumentException("Account with this number already exists.");
        }

        Account account;
        switch (type) {
            case SAVINGS:
                account = new SavingsAccount(accountNumber, holderName, initialBalance, extraValue);
                break;
            case CHECKING:
                account = new CheckingAccount(accountNumber, holderName, initialBalance, extraValue);
                break;
            default:
                throw new IllegalArgumentException("Unsupported account type: " + type);
        }

        accounts.put(accountNumber, account);

        if (initialBalance > 0) {
            recordTransaction(accountNumber, TransactionType.DEPOSIT, initialBalance,
                    "Initial balance");
        }

        saveAll();
        return account;
    }

    public Account getAccount(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        return account;
    }

    public void deposit(String accountNumber, double amount) {
        Account account = getAccount(accountNumber);
        account.deposit(amount);
        recordTransaction(accountNumber, TransactionType.DEPOSIT, amount, "Deposit");
        saveAll();
    }

    public void withdraw(String accountNumber, double amount) {
        Account account = getAccount(accountNumber);
        account.withdraw(amount);
        recordTransaction(accountNumber, TransactionType.WITHDRAWAL, amount, "Withdrawal");
        saveAll();
    }

    private void recordTransaction(String accountNumber,
                                   TransactionType type,
                                   double amount,
                                   String note) {
        Transaction tx = new Transaction(
                LocalDateTime.now(),
                accountNumber,
                type,
                amount,
                note
        );
        transactions.add(tx);
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    public List<Account> getAccountsSortedByNumber() {
        List<Account> list = new ArrayList<>(accounts.values());
        list.sort(Comparator.comparing(Account::getAccountNumber));
        return list;
    }

    public List<Account> getAccountsSortedByBalanceDesc() {
        List<Account> list = new ArrayList<>(accounts.values());
        list.sort(Comparator.comparingDouble(Account::getBalance).reversed());
        return list;
    }

    public List<Transaction> getTransactionsLatestFirst() {
        List<Transaction> list = new ArrayList<>(transactions);
        list.sort(Comparator.comparing(Transaction::getDateTime).reversed());
        return list;
    }

    public void saveAll() {
        saveAccountsToFile();
        saveTransactionsToFile();
    }

    private void saveAccountsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ACCOUNTS_FILE))) {
            for (Account account : accounts.values()) {
                String extraRaw;
                if (account instanceof SavingsAccount) {
                    extraRaw = ((SavingsAccount) account).getRawExtra();
                } else if (account instanceof CheckingAccount) {
                    extraRaw = ((CheckingAccount) account).getRawExtra();
                } else {
                    extraRaw = "0.0";
                }
                writer.println(String.join(";",
                        account.getAccountType().name(),
                        account.getAccountNumber(),
                        account.getAccountHolderName(),
                        String.valueOf(account.getBalance()),
                        extraRaw
                ));
            }
        } catch (IOException e) {
            System.err.println("Failed to save accounts: " + e.getMessage());
        }
    }

    private void saveTransactionsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TRANSACTIONS_FILE))) {
            for (Transaction tx : transactions) {
                writer.println(tx.toDataString());
            }
        } catch (IOException e) {
            System.err.println("Failed to save transactions: " + e.getMessage());
        }
    }

    private void loadAccountsFromFile() {
        File file = new File(ACCOUNTS_FILE);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            accounts.clear();
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length < 5) {
                    continue;
                }
                AccountType type = AccountType.fromString(parts[0]);
                String accNumber = parts[1];
                String holder = parts[2];
                double balance = Double.parseDouble(parts[3]);
                double extra = Double.parseDouble(parts[4]);

                Account account;
                switch (type) {
                    case SAVINGS:
                        account = new SavingsAccount(accNumber, holder, balance, extra);
                        break;
                    case CHECKING:
                        account = new CheckingAccount(accNumber, holder, balance, extra);
                        break;
                    default:
                        continue;
                }
                accounts.put(accNumber, account);
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Failed to load accounts: " + e.getMessage());
        }
    }

    private void loadTransactionsFromFile() {
        File file = new File(TRANSACTIONS_FILE);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            transactions.clear();
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                try {
                    Transaction tx = Transaction.fromDataString(line);
                    transactions.add(tx);
                } catch (Exception ex) {
                    System.err.println("Invalid transaction line: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to load transactions: " + e.getMessage());
        }
    }
}
