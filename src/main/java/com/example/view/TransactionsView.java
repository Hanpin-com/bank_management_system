package com.example.view;

import com.example.model.Account;
import com.example.service.Bank;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TransactionsView {

    private final Bank bank;
    private final TextArea output;

    private TextField txtAccNumberTx;
    private TextField txtAmountTx;

    public TransactionsView(Bank bank, TextArea output) {
        this.bank = bank;
        this.output = output;
    }

    public Tab getTab() {
        Tab tab = new Tab("Transactions");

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

        Label sectionTitle = new Label("Account Transactions");
        sectionTitle.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 17));
        sectionTitle.setStyle("-fx-text-fill: #111827;");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(10);

        Label lblAccNumber = new Label("Account Number:");
        txtAccNumberTx = new TextField();
        txtAccNumberTx.setPromptText("e.g. AC001");

        Label lblAmount = new Label("Amount:");
        txtAmountTx = new TextField();
        txtAmountTx.setPromptText("e.g. 250");

        Button btnDeposit = new Button("Deposit");
        Button btnWithdraw = new Button("Withdraw");
        Button btnDetails = new Button("Show Account Details");

        String primaryButtonStyle =
                "-fx-background-color: #1e40af;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;";

        String dangerButtonStyle =
                "-fx-background-color: #b91c1c;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;";

        String neutralButtonStyle =
                "-fx-background-color: #6b7280;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;";

        btnDeposit.setStyle(primaryButtonStyle);
        btnWithdraw.setStyle(dangerButtonStyle);
        btnDetails.setStyle(neutralButtonStyle);

        btnDeposit.setOnAction(e -> handleDeposit());
        btnWithdraw.setOnAction(e -> handleWithdraw());
        btnDetails.setOnAction(e -> handleShowDetails());

        grid.add(lblAccNumber, 0, 0);
        grid.add(txtAccNumberTx, 1, 0);
        grid.add(lblAmount, 0, 1);
        grid.add(txtAmountTx, 1, 1);

        HBox buttonRow = new HBox(10, btnDeposit, btnWithdraw, btnDetails);
        buttonRow.setAlignment(Pos.CENTER_LEFT);
        buttonRow.setPadding(new Insets(12, 0, 0, 0));

        card.getChildren().addAll(sectionTitle, grid, buttonRow);

        StackPane wrapper = new StackPane(card);
        wrapper.setPadding(new Insets(15));

        tab.setContent(wrapper);
        return tab;
    }

    private void handleDeposit() {
        String accNumber = txtAccNumberTx.getText().trim();
        String amountText = txtAmountTx.getText().trim();

        try {
            double amount = parsePositiveNumber(amountText, "Amount");
            bank.deposit(accNumber, amount);
            Account acc = bank.getAccount(accNumber);
            appendOutput(String.format(
                    "Deposit successful. New balance for %s: %.2f%n%n",
                    acc.getAccountNumber(),
                    acc.getBalance()
            ));
            txtAmountTx.clear();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void handleWithdraw() {
        String accNumber = txtAccNumberTx.getText().trim();
        String amountText = txtAmountTx.getText().trim();

        try {
            double amount = parsePositiveNumber(amountText, "Amount");
            bank.withdraw(accNumber, amount);
            Account acc = bank.getAccount(accNumber);
            appendOutput(String.format(
                    "Withdrawal successful. New balance for %s: %.2f%n%n",
                    acc.getAccountNumber(),
                    acc.getBalance()
            ));
            txtAmountTx.clear();
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private void handleShowDetails() {
        String accNumber = txtAccNumberTx.getText().trim();
        try {
            Account acc = bank.getAccount(accNumber);
            appendOutput("Account details:\n" + acc + "\n\n");
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    private double parsePositiveNumber(String text, String fieldName) {
        double value = parseNonNegativeNumber(text, fieldName);
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than 0.");
        }
        return value;
    }

    private double parseNonNegativeNumber(String text, String fieldName) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(fieldName + " is required.");
        }
        try {
            double value = Double.parseDouble(text);
            if (value < 0) {
                throw new IllegalArgumentException(fieldName + " cannot be negative.");
            }
            return value;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " must be a valid number.");
        }
    }

    private void appendOutput(String message) {
        output.appendText(message);
    }

    private void showError(String errorMessage) {
        appendOutput("ERROR: " + errorMessage + "\n\n");
    }
}
