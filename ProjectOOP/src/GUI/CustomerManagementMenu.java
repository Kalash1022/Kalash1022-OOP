package GUI;

import customer.*;
import javafx.beans.property.*;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CustomerManagementMenu {

    private static Label detailLabel;

    public static Scene menu(Stage stage, String position) {

        // ==== Title ====
        Label title = new Label("Customer Management");
        title.setStyle(StyledComponent.TITLE_STYLE);

        // ==== Search Section ====
        ComboBox<String> searchType = new ComboBox<>();
        searchType.getItems().addAll("ID", "Name", "Email", "Phone Number");
        searchType.setValue("ID");

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search customers");

        Button searchButton = StyledComponent.createSearchButton();
        Button searchReset = StyledComponent.createResetButton();

        HBox searchBox = new HBox(10, searchType, searchBar, searchButton, searchReset);
        searchBox.setAlignment(Pos.CENTER_LEFT);

        VBox topPane = new VBox(10, title, searchBox);
        topPane.setPadding(new Insets(12, 20, 12, 20));
        topPane.setStyle("-fx-background-color: #f7f9fb;");

        // ==== Table ====
        TableView<Customer> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-border-color: #ccc; -fx-background-color: white;");

        TableColumn<Customer, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getID()).asObject());

        TableColumn<Customer, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));

        TableColumn<Customer, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEmail()));

        TableColumn<Customer, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPhoneNumber()));

        TableColumn<Customer, Void> actionCol = new TableColumn<>("Actions");
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button btn = StyledComponent.createSeeButton();

            {
                btn.setOnAction(e -> {
                    Customer c = getTableView().getItems().get(getIndex());
                    detailLabel.setText(c.display());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        table.getColumns().addAll(idCol, nameCol, emailCol, phoneCol, actionCol);

        ObservableList<Customer> customers = FXCollections.observableArrayList(CustomerManagement.getCustomers().values());
        table.setItems(customers);

        // ==== Detail Pane ====
        Label detailTitle = new Label("Customer Details");
        detailTitle.setStyle("-fx-font-size: 16px; -fx-text-fill: #2c3e50; -fx-font-weight: bold;");

        detailLabel = new Label("Click 'See' to view customer information.");
        detailLabel.setWrapText(true);
        detailLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #2c3e50;");

        ScrollPane detailPane = new ScrollPane(detailLabel);
        detailPane.setFitToWidth(true);
        detailPane.setPrefHeight(160);
        detailPane.setStyle("-fx-background: white; -fx-border-color: #ccc;");

        VBox detailBox = new VBox(6, detailTitle, detailPane);
        detailBox.setPadding(new Insets(12, 20, 12, 20));

        // ==== Remove Customer ====
        TextField removeField = new TextField();
        removeField.setPromptText("Enter ID to remove");

        Button removeButton = StyledComponent.createRemoveButton("Remove");

        HBox removeBox = new HBox(10, removeField, removeButton);
        removeBox.setAlignment(Pos.CENTER_LEFT);
        removeBox.setPadding(new Insets(5, 20, 5, 20));

        // ==== Back Button ====
        Button backButton = StyledComponent.createBackButton();
        backButton.setOnAction(e -> {
            if (position.equalsIgnoreCase("manager")) stage.setScene(Menu.managerMenu(stage));
            else stage.setScene(Menu.employeeMenu(stage));
        });

        HBox backBox = new HBox(backButton);
        backBox.setAlignment(Pos.BOTTOM_LEFT);
        backBox.setPadding(new Insets(10, 20, 20, 20));

        // ==== Root Layout ====
        BorderPane root = new BorderPane();
        root.setTop(topPane);
        root.setCenter(table);
        root.setBottom(new VBox(detailBox, removeBox, backBox));
        root.setStyle(StyledComponent.BACKGROUND_STYLE);

        Scene scene = new Scene(root, 900, 680);

        // ==== Functionality ====

        // Search when pressing Enter
        searchBar.setOnAction(e -> CustomerManagement.performSearch(searchType, searchBar, table));

        // Search button click
        searchButton.setOnAction(e -> CustomerManagement.performSearch(searchType, searchBar, table));

        // Reset search
        searchReset.setOnAction(e -> {
            customers.setAll(CustomerManagement.getCustomers().values());
            table.setItems(customers);
            searchBar.clear();
            searchType.setValue("ID");
        });

        // Remove customer
        removeButton.setOnAction(e -> {
            String input = removeField.getText().trim();
            if (!input.matches("\\d+")) {
                showAlert("Invalid ID", "Please enter a numeric ID.");
                return;
            }
            int id = Integer.parseInt(input);
            if (CustomerManagement.removeCustomer(id)) {
                customers.setAll(CustomerManagement.getCustomers().values());
                table.setItems(customers);
                removeField.clear();
                showAlert("Success", "Customer with ID " + id + " has been removed.");
            } else {
                showAlert("Not Found", "Customer with ID " + id + " does not exist.");
            }
        });

        return scene;
    }


    private static void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
