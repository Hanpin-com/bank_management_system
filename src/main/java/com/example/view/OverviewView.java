package com.example.view;

import com.example.model.Account;
import com.example.model.Transaction;
import com.example.service.Bank;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class OverviewView {

    private final Bank bank;
    private final TextArea output;

    public OverviewView(Bank bank, TextArea output) {
        this.bank = bank;
        this.output = output;
    }

    public Tab getTab() {
        Tab tab = new Tab("Overview");

        VBox card = new VBox(15);
        card.setPadding(new Insets(18));
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #eab308;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 10, 0.15, 0, 3);"
        );

        Label sectionTitle = new Label("View Accounts and Transactions");
        sectionTitle.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 17));
        sectionTitle.setStyle("-fx-text-fill: #111827;");

        Button btnShowAll = new Button("Show All Accounts");
        Button btnSortByNumber = new Button("Accounts Sorted by Number");
        Button btnSortByBalance = new Button("Accounts Sorted by Balance (High → Low)");
        Button btnShowTx = new Button("Show Transactions (Latest First)");
        Button btnSave = new Button("Save to Files");

        String overviewButtonStyle =
                "-fx-background-color: #1e40af;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;";

        String saveButtonStyle =
                "-fx-background-color: #eab308;" +
                        "-fx-text-fill: black;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;";

        btnShowAll.setStyle(overviewButtonStyle);
        btnSortByNumber.setStyle(overviewButtonStyle);
        btnSortByBalance.setStyle(overviewButtonStyle);
        btnShowTx.setStyle(overviewButtonStyle);
        btnSave.setStyle(saveButtonStyle);

        btnShowAll.setOnAction(e -> handleShowAllAccounts());
        btnSortByNumber.setOnAction(e -> handleShowAccountsSortedByNumber());
        btnSortByBalance.setOnAction(e -> handleShowAccountsSortedByBalance());
        btnShowTx.setOnAction(e -> handleShowTransactions());
        btnSave.setOnAction(e -> bank.saveAll());

        VBox buttonsBox = new VBox(10,
                btnShowAll,
                btnSortByNumber,
                btnSortByBalance,
                btnShowTx,
                btnSave
        );
        buttonsBox.setAlignment(Pos.TOP_LEFT);

        card.getChildren().addAll(sectionTitle, buttonsBox);

        StackPane wrapper = new StackPane(card);
        wrapper.setPadding(new Insets(15));

        tab.setContent(wrapper);
        return tab;
    }

    private void handleShowAllAccounts() {
        if (bank.getAllAccounts().isEmpty()) {
            appendOutput("No accounts in the system.\n\n");
            return;
        }
        StringBuilder sb = new StringBuilder("All accounts:\n");
        for (Account acc : bank.getAllAccounts()) {
            sb.append(acc)
              .append("\n----------------------\n");
        }
        sb.append("\n");
        appendOutput(sb.toString());
    }

    private void handleShowAccountsSortedByNumber() {
        if (bank.getAllAccounts().isEmpty()) {
            appendOutput("No accounts in the system.\n\n");
            return;
        }
        StringBuilder sb = new StringBuilder("Accounts sorted by account number:\n");
        for (Account acc : bank.getAccountsSortedByNumber()) {
            sb.append(acc)
              .append("\n----------------------\n");
        }
        sb.append("\n");
        appendOutput(sb.toString());
    }

    private void handleShowAccountsSortedByBalance() {
        if (bank.getAllAccounts().isEmpty()) {
            appendOutput("No accounts in the system.\n\n");
            return;
        }
        StringBuilder sb = new StringBuilder("Accounts sorted by balance (high to low):\n");
        for (Account acc : bank.getAccountsSortedByBalanceDesc()) {
            sb.append(acc)
              .append("\n----------------------\n");
        }
        sb.append("\n");
        appendOutput(sb.toString());
    }

    private void handleShowTransactions() {
        if (bank.getTransactionsLatestFirst().isEmpty()) {
            appendOutput("No transactions recorded yet.\n\n");
            return;
        }
        StringBuilder sb = new StringBuilder("Transactions (latest first):\n");
        for (Transaction tx : bank.getTransactionsLatestFirst()) {
            sb.append(tx).append("\n");
        }
        sb.append("\n");
        appendOutput(sb.toString());
    }

    private void appendOutput(String message) {
        output.appendText(message);
    }
}
