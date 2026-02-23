package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

public class InventoryApp extends Application {

    private Inventory inventory = new Inventory("Main Inventory");

    @Override
    public void start(Stage stage) {

        stage.setTitle("Inventory Management System");

        //  Prompt MySQL Password 
        TextInputDialog pwdDialog = new TextInputDialog();
        pwdDialog.setHeaderText("Enter your MySQL password:");
        Optional<String> result = pwdDialog.showAndWait();
        if (result.isPresent()) {
            DatabaseManager.setPassword(result.get());
        } else {
            System.exit(0); // Exit if no password provided
        }

        //  Layout 
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        //  Input Fields 
        TextField idField = new TextField();
        TextField nameField = new TextField();
        TextField qtyField = new TextField();
        TextField priceField = new TextField();
        TextField descField = new TextField();

        //  Labels 
        grid.add(new Label("Product ID:"), 0, 0);
        grid.add(idField, 1, 0);

        grid.add(new Label("Name:"), 0, 1);
        grid.add(nameField, 1, 1);

        grid.add(new Label("Quantity:"), 0, 2);
        grid.add(qtyField, 1, 2);

        grid.add(new Label("Price:"), 0, 3);
        grid.add(priceField, 1, 3);

        grid.add(new Label("Description:"), 0, 4);
        grid.add(descField, 1, 4);

        //  Buttons 
        Button addButton = new Button("Add Item");
        Button removeButton = new Button("Remove Item");
        Button searchButton = new Button("Search Item");
        grid.add(addButton, 0, 5);
        grid.add(removeButton, 1, 5);
        grid.add(searchButton, 0, 6);

        // Output Area 
        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(150);
        grid.add(outputArea, 0, 7, 2, 1);

        Label messageLabel = new Label();
        grid.add(messageLabel, 0, 8, 2, 1);

        //  Load Existing Items from DB 
        try {
            ArrayList<InventoryItem> items = DatabaseManager.getAllItems();
            for (InventoryItem item : items) {
                inventory.addProduct(item);
                outputArea.appendText(item.toString() + "\n");
            }
        } catch (SQLException e) {
            messageLabel.setText("Error loading DB: " + e.getMessage());
        }

        //  EVENT 1: Add Item 
        addButton.setOnAction(e -> {
            try {
                String id = idField.getText();
                String name = nameField.getText();
                int qty = Integer.parseInt(qtyField.getText());
                double price = Double.parseDouble(priceField.getText());
                String desc = descField.getText();

                if (!InventoryValidator.isValidProductId(id)
                        || !InventoryValidator.isValidQuantity(qty)
                        || !InventoryValidator.isValidPrice(price)) {
                    messageLabel.setText("Invalid input values.");
                    return;
                }

                InventoryItem item = new InventoryItem(id, name, qty, price, desc);
                inventory.addProduct(item);
                outputArea.appendText(item.toString() + "\n");

                try {
                    DatabaseManager.addItem(item);
                    messageLabel.setText("Item added to inventory & DB.");
                } catch (SQLException ex) {
                    messageLabel.setText("DB error: " + ex.getMessage());
                }

            } catch (Exception ex) {
                messageLabel.setText("Error: Please enter valid data.");
            }
        });

        //  EVENT 2: Remove Item 
        removeButton.setOnAction(e -> {
            String id = idField.getText();
            if (inventory.removeProduct(id)) {
                outputArea.clear();
                for (InventoryItem item : inventory.getAllProducts()) {
                    outputArea.appendText(item.toString() + "\n");
                }

                try {
                    DatabaseManager.removeItem(id);
                    messageLabel.setText("Item removed from inventory & DB.");
                } catch (SQLException ex) {
                    messageLabel.setText("DB error: " + ex.getMessage());
                }

            } else {
                messageLabel.setText("Item not found.");
            }
        });

        //  EVENT 3: Search Item (Optional) 
        searchButton.setOnAction(e -> {
            InventoryItem item = inventory.searchProduct(idField.getText());
            if (item != null) {
                outputArea.setText(item.toString());
                messageLabel.setText("Item found in inventory.");
            } else {
                messageLabel.setText("Item not found.");
            }
        });

        //  Scene 
        Scene scene = new Scene(grid, 550, 550);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}