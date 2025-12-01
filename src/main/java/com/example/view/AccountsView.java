package com.example.view;

import com.example.model.Account;
import com.example.model.AccountType;
import com.example.service.Bank;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class AccountsView {

    private final Bank bank;
    private final TextArea output;

    private TextField txtAccNumberCreate;
    private TextField txtHolderNameCreate;
    private TextField txtInitialBalanceCreate;
    private ComboBox<String> cbAccountType;
    private TextField txtExtraValue;

    public AccountsView(Bank bank, TextArea output) {
        this.bank = bank;
        this.output = output;
    }

    public Tab getTab() {
        Tab tab = new Tab("Accounts");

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

        Label sectionTitle = new Label("Create New Account");
        sectionTitle.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 17));
        sectionTitle.setStyle("-fx-text-fill: #111827;");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(10);

        Label lblAccNumber = new Label("Account Number:");
        txtAccNumberCreate = new TextField();
        txtAccNumberCreate.setPromptText("e.g. AC001");

        Label lblHolderName = new Label("Holder Name:");
        txtHolderNameCreate = new TextField();
        txtHolderNameCreate.setPromptText("Full name");

        Label lblInitialBalance = new Label("Initial Balance:");
        txtInitialBalanceCreate = new TextField();
        txtInitialBalanceCreate.setPromptText("e.g. 1000");

        Label lblType = new Label("Account Type:");
        cbAccountType = new ComboBox<>();
        cbAccountType.getItems().addAll("SAVINGS", "CHECKING");
        cbAccountType.getSelectionModel().selectFirst();

        Label lblExtra = new Label("Extra Value:");
        txtExtraValue = new TextField();
        txtExtraValue.setPromptText("Savings: interest (0.02) | Checking: overdraft");

        Button btnCreate = new Button("Create Account");
        btnCreate.setStyle(
                "-fx-background-color: #eab308;" +
                        "-fx-text-fill: black;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;"
        );
        btnCreate.setOnAction(e -> handleCreateAccount());

        grid.add(lblAccNumber, 0, 0);
        grid.add(txtAccNumberCreate, 1, 0);
        grid.add(lblHolderName, 0, 1);
        grid.add(txtHolderNameCreate, 1, 1);
        grid.add(lblInitialBalance, 0, 2);
        grid.add(txtInitialBalanceCreate, 1, 2);
        grid.add(lblType, 0, 3);
        grid.add(cbAccountType, 1, 3);
        grid.add(lblExtra, 0, 4);
        grid.add(txtExtraValue, 1, 4);

        HBox buttonRow = new HBox(btnCreate);
        buttonRow.setAlignment(Pos.CENTER_RIGHT);
        buttonRow.setPadding(new Insets(10, 0, 0, 0));

        card.getChildren().addAll(sectionTitle, grid, buttonRow);

        StackPane wrapper = new StackPane(card);
        wrapper.setPadding(new Insets(15));

        tab.setContent(wrapper);
        return tab;
    }

    private void handleCreateAccount() {
        String accNumber = txtAccNumberCreate.getText().trim();
        String holder = txtHolderNameCreate.getText().trim();
        String balanceText = txtInitialBalanceCreate.getText().trim();
        String typeText = cbAccountType.getValue();
        String extraText = txtExtraValue.getText().trim();

        try {
            double initialBalance = parseNonNegativeNumber(balanceText, "Initial balance");
            double extra = parseNonNegativeNumber(extraText, "Extra value (interest/overdraft)");
            AccountType type = AccountType.fromString(typeText);

            Account acc = bank.createAccount(accNumber, holder, type, initialBalance, extra);

            appendOutput("Account created successfully:\n" + acc + "\n\n");

            txtAccNumberCreate.clear();
            txtHolderNameCreate.clear();
            txtInitialBalanceCreate.clear();
            txtExtraValue.clear();

        } catch (Exception ex) {
            showError(ex.getMessage());
        }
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
