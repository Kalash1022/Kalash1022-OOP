package GUI;

import expense.*;
import javafx.application.*;
import javafx.beans.property.*;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import javafx.stage.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ExpenseManagementMenu {
    private static TextArea detail;

    public static Scene menu(Stage stage, String position) {
        ExpenseManagement expenseManagement = new ExpenseManagement();
        ObservableList<Expense> expenseList = FXCollections.observableArrayList(expenseManagement.getExpenses().values());

        TableView<Expense> table = createExpenseTable(expenseList);

        // ==== Title ====
        Label title = new Label("Expense Management");
        title.setStyle(StyledComponent.TITLE_STYLE);

        // ==== Search Section ====
        ComboBox<String> searchType = new ComboBox<>();
        searchType.getItems().addAll("ID", "Expense name", "Date");
        searchType.setValue("ID");

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search expenses...");

        Button searchBtn = StyledComponent.createSearchButton();
        Button resetBtn = StyledComponent.createResetButton();

        HBox searchPane = new HBox(10, searchType, searchBar, searchBtn, resetBtn);
        searchPane.setAlignment(Pos.CENTER_LEFT);
        searchPane.setPadding(new Insets(10));

        // ==== Action Buttons ====
        Button addBtn = StyledComponent.createAddButton("Add Expense");
        TextField removeField = new TextField();
        removeField.setPromptText("ID to remove");
        removeField.setPrefWidth(120);
        Button removeBtn = StyledComponent.createRemoveButton("Remove");

        HBox actionBox = new HBox(10, addBtn, removeField, removeBtn);
        actionBox.setAlignment(Pos.CENTER_LEFT);
        actionBox.setPadding(new Insets(0, 0, 5, 0));

        // ==== Detail Section ====
        Label detailTitle = new Label("Expense Details");
        detailTitle.setStyle("-fx-font-size: 15px; -fx-text-fill: #2c3e50; -fx-font-weight: bold;");

        detail = new TextArea("Click 'See' to view expense details.");
        detail.setWrapText(true);
        detail.setEditable(false);
        detail.setPrefHeight(130);

        VBox detailBox = new VBox(6, detailTitle, detail);
        detailBox.setPadding(new Insets(5, 0, 5, 0));

        // ==== Back Button ====
        Button backBtn = StyledComponent.createBackButton();
        backBtn.setOnAction(e -> {
            if (position.equalsIgnoreCase("manager")) stage.setScene(Menu.managerMenu(stage));
            else stage.setScene(Menu.employeeMenu(stage));
        });

        HBox backBox = new HBox(backBtn);
        backBox.setAlignment(Pos.BOTTOM_LEFT);
        backBox.setPadding(new Insets(10, 0, 10, 0));

        // ==== Layout Assembly ====
        VBox topPane = new VBox(6, title, searchPane);
        VBox bottomPane = new VBox(10, actionBox, detailBox, backBox);
        topPane.setPadding(new Insets(8, 20, 8, 20));
        bottomPane.setPadding(new Insets(0, 20, 20, 20));

        BorderPane root = new BorderPane();
        root.setTop(topPane);
        root.setCenter(table);
        root.setBottom(bottomPane);
        root.setStyle(StyledComponent.BACKGROUND_STYLE);

        Scene scene = new Scene(root, 950, 700);

        // ==== Functionalities ====
        searchBtn.setOnAction(e -> ExpenseManagement.performSearch(searchType, searchBar, expenseManagement, table));
        searchBar.setOnAction(e -> ExpenseManagement.performSearch(searchType, searchBar, expenseManagement, table));

        resetBtn.setOnAction(e -> {
            table.setItems(FXCollections.observableArrayList(expenseManagement.getExpenses().values()));
            searchBar.clear();
            searchType.setValue("ID");
        });

        addBtn.setOnAction(e -> showAddDialog(stage, expenseManagement, table));
        removeBtn.setOnAction(e -> handleRemoveExpense(expenseManagement, table, removeField));

        return scene;
    }

    private static TableView<Expense> createExpenseTable(ObservableList<Expense> expenseList) {
        TableView<Expense> table = new TableView<>(expenseList);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-border-color: #ccc; -fx-background-color: white;");
        table.setPrefHeight(450);

        TableColumn<Expense, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().getID()).asObject());

        TableColumn<Expense, String> nameCol = new TableColumn<>("Expense name");
        nameCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getExpenseType()));

        TableColumn<Expense, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getPaidDate().toString()));

        TableColumn<Expense, Void> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button btn = StyledComponent.createSeeButton();
            {
                btn.setOnAction(e -> {
                    Expense ex = getTableView().getItems().get(getIndex());
                    detail.setText(ex.display());
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        table.getColumns().addAll(idCol, nameCol, dateCol, actionCol);
        return table;
    }

    private static void handleRemoveExpense(ExpenseManagement expenseManagement, TableView<Expense> table, TextField removeField) {
        try {
            int id = Integer.parseInt(removeField.getText().trim());
            if (expenseManagement.getExpenses().containsKey(id)) {
                expenseManagement.removeExpense(id);
                table.setItems(FXCollections.observableArrayList(expenseManagement.getExpenses().values()));
                table.refresh();
                removeField.clear();
                showAlert("Removed", "Expense with ID " + id + " has been removed.");
            } else {
                showAlert("Not Found", "Expense with ID " + id + " not found.");
            }
        } catch (NumberFormatException ignored) {
            showAlert("Invalid Input", "Please enter a valid numeric ID.");
        }
    }

    private static void showAddDialog(Stage parent, ExpenseManagement expenseManagement, TableView<Expense> table) {
        Stage dialog = new Stage();
        dialog.setTitle("Add Expense");
        dialog.initOwner(parent);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setVgap(10);
        grid.setHgap(10);

        TextField typeField = new TextField();
        TextField dateField = new TextField();
        dateField.setPromptText("yyyy-MM-dd");
        TextField amountField = new TextField();

        grid.add(new Label("Expense Name:"), 0, 0);
        grid.add(typeField, 1, 0);
        grid.add(new Label("Paid Date:"), 0, 1);
        grid.add(dateField, 1, 1);
        grid.add(new Label("Amount:"), 0, 2);
        grid.add(amountField, 1, 2);

        Button submit = StyledComponent.createPrimaryButton("Add", 70, 15);
        grid.add(submit, 1, 3);

        submit.setOnAction(e -> {
            try {
                String type = typeField.getText().trim();
                LocalDate date = LocalDate.parse(dateField.getText(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                double amount = Double.parseDouble(amountField.getText().trim());

                if (type.isEmpty()) {
                    showAlert("Error", "Expense name cannot be empty.");
                    return;
                }
                if (amount <= 0) {
                    showAlert("Error", "Amount must be greater than 0.");
                    return;
                }

                expenseManagement.addExpense(new Expense(type, date, amount));
                table.setItems(FXCollections.observableArrayList(expenseManagement.getExpenses().values()));
                table.refresh();
                dialog.close();
            } catch (NumberFormatException ex) {
                showAlert("Error", "Invalid number format for amount.");
            } catch (DateTimeParseException ex) {
                showAlert("Error", "Invalid date format. Use yyyy-MM-dd.");
            }
        });

        dialog.setScene(new Scene(grid));
        dialog.showAndWait();
    }

    private static void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
