package com.example;

import com.example.service.Bank;
import com.example.view.AccountsView;
import com.example.view.TransactionsView;
import com.example.view.OverviewView;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class App extends Application {

    private Bank bank;
    private TextArea txtOutput;

    @Override
    public void start(Stage stage) {
        bank = new Bank();

        stage.setTitle("Bank Management System - Enhanced UI (Interview Edition)");

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #ffffff, #f9fafb, #f1f5f9);"
        );

        // Header
        VBox headerBox = new VBox(2);
        headerBox.setPadding(new Insets(12, 15, 18, 15));
        headerBox.setAlignment(Pos.CENTER_LEFT);
        headerBox.setStyle(
                "-fx-background-color: linear-gradient(to right, #1e293b, #0f172a);" +
                        "-fx-background-radius: 10;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0.2, 0, 5);"
        );

        Label titleLabel = new Label("Bank Management System");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        titleLabel.setStyle("-fx-text-fill: white;");

        Label subtitleLabel = new Label("Accounts • Transactions • Sorting • Logs");
        subtitleLabel.setFont(Font.font("Segoe UI", 13));
        subtitleLabel.setStyle("-fx-text-fill: #e5e7eb;");

        headerBox.getChildren().addAll(titleLabel, subtitleLabel);
        root.setTop(headerBox);

        // Center: Tabs + Output
        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        txtOutput = new TextArea();
        txtOutput.setEditable(false);
        txtOutput.setWrapText(true);
        txtOutput.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-font-family: 'Consolas', monospace;"
        );

        VBox outputContainer = new VBox(5);
        Label outputLabel = new Label("System Output");
        outputLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        outputLabel.setStyle("-fx-text-fill: #111827;");
        VBox.setVgrow(txtOutput, Priority.ALWAYS);
        outputContainer.getChildren().addAll(outputLabel, txtOutput);

        // views
        AccountsView accountsView = new AccountsView(bank, txtOutput);
        TransactionsView transactionsView = new TransactionsView(bank, txtOutput);
        OverviewView overviewView = new OverviewView(bank, txtOutput);

        tabPane.getTabs().addAll(
                accountsView.getTab(),
                transactionsView.getTab(),
                overviewView.getTab()
        );

        SplitPane splitPane = new SplitPane();
        splitPane.setOrientation(Orientation.VERTICAL);
        splitPane.getItems().addAll(tabPane, outputContainer);
        splitPane.setDividerPositions(0.60);

        root.setCenter(splitPane);

        Scene scene = new Scene(root, 980, 740);
        stage.setScene(scene);
        stage.setOnCloseRequest(e -> bank.saveAll());
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
