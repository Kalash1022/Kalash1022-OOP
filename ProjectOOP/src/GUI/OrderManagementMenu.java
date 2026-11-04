package GUI;

import order.*;
import product.*;
import customer.*;
import expense.Expense;
import expense.ExpenseManagement;
import javafx.application.*;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.beans.property.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.awt.Font;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList; // Don't forget to import ArrayList

public class OrderManagementMenu {
    public static Scene menu(Stage stage, String position) {

        // Khai báo nút back
        //Button back = new Button("← Back");
    	Button back = StyledComponent.createBackButton();
        back.setLayoutX(0);
        back.setLayoutY(600);

        // Chế độ tìm kiếm
        ComboBox<String> searchSelect = new ComboBox<>();
        searchSelect.getItems().addAll("ID", "Customer name", "Date");
        searchSelect.setMaxWidth(100);
        searchSelect.setValue("ID");
        TextField searchBar = new TextField();
        searchBar.setPromptText("Search orders");
        searchBar.setStyle("-fx-background-radius: 6px");
        searchBar.setMaxWidth(200);
        
        Button searchBtn=StyledComponent.createSearchButton();
        Button resetBtn = StyledComponent.createResetButton();
        
        HBox searchPane = new HBox(10,searchSelect, searchBar,searchBtn,resetBtn);
        searchPane.setAlignment(Pos.CENTER_LEFT);
        searchPane.setPadding(new Insets(10));
        
        //searchPane.getChildren().add(resetBtn);

        // Các thành phần bên dưới orderTable
        
        
        //left Pane
        FlowPane leftPane = new FlowPane();
        leftPane.setPrefWidth(350);
        leftPane.setPrefHeight(200);
        leftPane.setHgap(20);
        leftPane.setPadding(new Insets(10, 0, 0, 70));
        

        // Tạo các nút
        Button btnAddOrder = StyledComponent.createAddButton("Add Order");
        btnAddOrder.setMaxWidth(130);
        Button btnRemoveOrder = StyledComponent.createRemoveButton("Remove");
        btnRemoveOrder.setMaxWidth(110);

        TextField removeBar = new TextField();
        removeBar.setPromptText("Remove by ID");
        removeBar.setPrefWidth(200);
        BooleanProperty isRemoveBarVisible = new SimpleBooleanProperty(false);

        
        //right Pane
        VBox rightPane = new VBox(10);
        rightPane.setPadding(new Insets(10,0,0,0));
        Label detailTitle = new Label("Order Details");
        detailTitle.setStyle("-fx-font-size: 15px; -fx-text-fill: #2c3e50; -fx-font-weight: bold;");
        
        Label info = new Label("bang ghi thong tin order chi tiet(khi an nut xem).\n");
        ScrollPane scroll = new ScrollPane();
        scroll.setFitToWidth(false);
        scroll.setPannable(true);
        scroll.setPrefViewportHeight(200);
        scroll.setPrefViewportWidth(520);

        scroll.setContent(info);
        leftPane.getChildren().addAll(btnAddOrder, btnRemoveOrder);
        rightPane.getChildren().add(detailTitle);
        rightPane.getChildren().add(scroll);
        FlowPane fPane = new FlowPane(leftPane, rightPane);

        // orderTable
        TableView<Order> orderTable = new TableView<>();
        orderTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        orderTable.setMaxHeight(450);

        // cot
        TableColumn<Order, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getID()).asObject());
        TableColumn<Order, String> customerCol = new TableColumn<>("Customer name");
        customerCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCustomer().getName()));
        customerCol.setPrefWidth(250);
        TableColumn<Order, Double> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getTotalAmount()).asObject());
        amountCol.setPrefWidth(150);
        TableColumn<Order, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getOrderDate().toString()));

        // Cột Hành động với nút
        TableColumn<Order, Void> actionCol = new TableColumn<>("");
        actionCol.setCellFactory(col -> new TableCell<Order, Void>() {
            private final Button btn = StyledComponent.createSeeButton();

            {
                btn.setOnAction(e -> {
                    Order order = getTableView().getItems().get(getIndex());
                    info.setText(order.display());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                }
            }
        });

        orderTable.getColumns().addAll(idCol, customerCol, dateCol, amountCol, actionCol);

        // Khởi tạo và thêm thông tin vào bảng
        OrderManagement orderManagement = new OrderManagement();
        ObservableList<Order> orderInTable = FXCollections.observableArrayList(orderManagement.getOrders().values());
        orderTable.setItems(orderInTable);

        // Tạo root và thêm vào scene
        VBox root = new VBox(searchPane, orderTable, fPane, back);
        Scene scene = new Scene(root, 900, 710);
        stage.setResizable(false);

        //-----------------------------------------------------------------------------action
        searchBar.setOnAction(e -> OrderManagement.performSearch(searchSelect, searchBar, orderTable));
        searchBtn.setOnAction(e ->OrderManagement.performSearch(searchSelect, searchBar, orderTable) );
        resetBtn.setOnAction(e -> {
            ObservableList<Order> updatedOrderInTable = FXCollections.observableArrayList(orderManagement.getOrders().values());
            orderTable.setItems(updatedOrderInTable);
            orderTable.refresh();
            searchBar.clear();
        });

        btnRemoveOrder.setOnAction(e -> {
            if (!isRemoveBarVisible.get()) {
                leftPane.getChildren().add(removeBar);
                leftPane.setMargin(removeBar, new Insets(10, 0, 0, 0));
                isRemoveBarVisible.set(true);
            }
        });

        // Xử lý nút Add Order
        btnAddOrder.setOnAction(e -> showAddDialog(stage,orderManagement,orderTable,orderInTable)
        );


        // Khi người dùng nhấn Enter trong removeBar
        removeBar.setOnAction(e -> {
            String input = removeBar.getText().trim();

            // Validate input: ensure it's a number
            if (!input.matches("\\d+")) {
                showAlert("Error", "Please enter a valid numeric ID to remove.");
                return;
            }

            int id = Integer.parseInt(input);
            if (orderManagement.removeOrder(id)) {
                ObservableList<Order> updatedList = FXCollections.observableArrayList(orderManagement.getOrders().values());
                orderTable.setItems(updatedList);
                orderTable.refresh();
                removeBar.clear();
                showAlert("Success", "Order removed successfully!");
            } else {
                showAlert("Error", "Order with ID " + id + " not found or could not be removed.");
            }
        });

        back.setOnAction(e -> {
            if (position.equalsIgnoreCase("manager"))
                stage.setScene(Menu.managerMenu(stage));
            else if (position.equalsIgnoreCase("employee"))
                stage.setScene(Menu.employeeMenu(stage));
        });
        return scene;
    }
    
    
    private static void showAddDialog(Stage parent, OrderManagement orderManagement, TableView<Order> orderTable,ObservableList<Order> orderInTable) {
        Stage dialog = new Stage();
        dialog.setTitle("Add Expense");
        dialog.initOwner(parent);
        
        GridPane grid= new GridPane();
        grid.setPadding(new Insets(15));
        grid.setVgap(10);
        grid.setHgap(10);

     // Form thêm Order
        
       
        
        TextField customerIdField = new TextField();
        customerIdField.setPromptText("Customer ID");
        grid.add(new Label("Customer ID:"), 0, 0);
        grid.add(customerIdField,1,0);
        
        
        
        
        ComboBox<String> typeOfOrderBox = new ComboBox<>();
        typeOfOrderBox.getItems().addAll("Online", "In-store");
        typeOfOrderBox.setPromptText("Select order type");
        grid.add(new Label("Type of Order:"), 0, 3);
        grid.add(typeOfOrderBox,1,3);
        
        TextField productIdField = new TextField();
        productIdField.setPromptText("Product ID");
        grid.add(new Label("Product ID:"), 0, 4);
        grid.add(productIdField, 1,4);
        
        
        Button addItemButton = StyledComponent.createAddButton("Add Item",120,15);
        grid.add(addItemButton, 1, 6);
        
        
        ListView<String> itemsListView = new ListView<>();
        itemsListView.setPrefHeight(100);
        grid.add(new Label("ITEMS LIST:"),1, 7);
        grid.add(itemsListView, 1, 8);

        // ADDED: TextField for Address
        TextField addressField = new TextField();
        addressField.setPromptText("Delivery Address");
        grid.add(new Label("Address:"), 0, 9);
        grid.add(addressField, 1, 9);

        Button confirmAddButton = StyledComponent.createPrimaryButton("Confirm", 120, 20);
        grid.add(confirmAddButton, 1, 10);
        Button cancelButton = StyledComponent.createRemoveButton("Cancel",120,20);
        grid.add(cancelButton, 1, 11);
        
        
        //Map<Product, Integer> tempProductQuantities = new LinkedHashMap<>();
        ArrayList<Product> tempProductInOrder=new ArrayList<Product>();
        //xư lí nút add Items
        addItemButton.setOnAction(e -> {
            try {
                int productId = Integer.parseInt(productIdField.getText().trim());
                //int quantity = Integer.parseInt(productQuantityField.getText().trim());

                // Assuming ProductManagement.getProductById exists and returns a Product object
                Product product = ProductManagement.getProductById(productId);

                if (product == null) {
                    showAlert("Error", "Product with ID " + productId + " not found.");
                    return;
                }
               
                // ADDED: Store Product
                tempProductInOrder.add(product);
                itemsListView.getItems().add("ID: "+ productId +" ,Name: " + product.getName());

                productIdField.clear();
               
            } catch (NumberFormatException ex) {
                showAlert("Error", "Product ID and quantity must be numbers.");
            }
        });
        
        
        //xử lý nút confirm
        confirmAddButton.setOnAction(e -> {
            try {
                int customerId = Integer.parseInt(customerIdField.getText().trim());
               
                String typeOfOrder = typeOfOrderBox.getValue();
                String address = addressField.getText().trim(); // ADDED: Get address from field

                Customer customer = CustomerManagement.getCustomers().get(customerId);
                if (customer == null) {
                    showAlert("Error", "Customer with ID " + customerId + " not found.");
                    return;
                }
                if (typeOfOrder == null) {
                    showAlert("Error", "Please select order type.");
                    return;
                }
                if (address.isEmpty()) { // ADDED: Validate address
                    showAlert("Error", "Please enter delivery address.");
                    return;
                }
                if (tempProductInOrder.isEmpty()) { // Check the new map
                    showAlert("Error", "Order must have at least one item.");
                    return;
                }

                // ADDED: Prepare the items map in the format expected by Order constructor

                // Use the constructor that takes Map<String, ArrayList<Product>>
                Order newOrder = new Order(customer, tempProductInOrder, 0, address, typeOfOrder);
                
                if (orderManagement.addOrder(newOrder)) {
                	for(Product p: tempProductInOrder) {
                		ProductManagement.removeProduct(p.getID());
                	}
                    orderInTable.add(newOrder);
                    orderTable.refresh();
                    customerIdField.clear();
                    
                    typeOfOrderBox.setValue(null);
                    productIdField.clear();
                   
                    itemsListView.getItems().clear();
                    addressField.clear(); // ADDED: Clear address field
                    tempProductInOrder.clear(); // ADDED: Clear the temporary map
                    showAlert("Success", "Order added successfully!");
                } else {
                    showAlert("Error", "Failed to add order. (Possible duplicate ID or other management logic issue)");
                }
            } catch (NumberFormatException ex) {
                showAlert("Error", "Customer ID and total amount must be numbers.");
            }
        });
        // Xử lý nút Cancel
        cancelButton.setOnAction(e -> {
            customerIdField.clear();
            
            typeOfOrderBox.setValue(null);
            productIdField.clear();
           
            itemsListView.getItems().clear();
            addressField.clear(); // ADDED: Clear address field
            tempProductInOrder.clear(); // ADDED: Clear the temporary map
        });

        dialog.setScene(new Scene(grid));
        dialog.showAndWait();
    }
    
    
    private static void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}