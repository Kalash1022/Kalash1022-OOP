package GUI;

import order.*;
import product.*;
import customer.*;
import employee.*;

import javafx.application.*;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.beans.property.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class EmployeeManagementMenu {

    public static Scene menu(Stage stage) {
        EmployeeManagement employeeManagement = new EmployeeManagement(); // Bạn nên chuyển sang Singleton như gợi ý trước
        ObservableList<Employee> employeeInTable = FXCollections.observableArrayList(employeeManagement.getEmployees().values());

        // ==== Title ====
        Label title = new Label("Employee Management");
        title.setStyle(StyledComponent.TITLE_STYLE);

        // ==== Search Bar ====
        ComboBox<String> searchSelect = new ComboBox<>();
        searchSelect.getItems().addAll("ID", "Employee name", "Position", "Start Date");
        searchSelect.setPrefWidth(150);
        searchSelect.setValue("ID");

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search employees");
        searchBar.setPrefWidth(250);
        searchBar.setStyle("-fx-background-radius: 8px; -fx-padding: 8px; -fx-border-color: #ccc; -fx-border-radius: 8px;");

        Button searchBtn = StyledComponent.createSearchButton();
        Button resetBtn = StyledComponent.createResetButton();

        HBox searchBox = new HBox(10, searchSelect, searchBar, searchBtn, resetBtn);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setPadding(new Insets(10, 0, 0, 0));

        // ==== Table ====
        TableView<Employee> employeeTable = new TableView<>(employeeInTable);
        employeeTable.setMaxHeight(450);
        employeeTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        employeeTable.setStyle("-fx-border-color: #ddd; -fx-background-radius: 8px; -fx-font-size: 13px;");

        TableColumn<Employee, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getID()).asObject());

        TableColumn<Employee, String> nameCol = new TableColumn<>("Employee Name");
        nameCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));

        TableColumn<Employee, String> positionCol = new TableColumn<>("Position");
        positionCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPosition()));

        TableColumn<Employee, String> dateCol = new TableColumn<>("Start Date");
        dateCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStartDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));

        TableColumn<Employee, Double> salaryCol = new TableColumn<>("Base Salary");
        salaryCol.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getBaseSalary()).asObject());

        TableColumn<Employee, Void> actionCol = new TableColumn<>("");
        actionCol.setCellFactory(col -> new TableCell<Employee, Void>() {
            private final Button seeBtn = StyledComponent.createSeeButton();
            {
                Tooltip.install(seeBtn, new Tooltip("See employee details"));
                seeBtn.setOnAction(e -> {
                   Object object = getTableView().getItems().get(getIndex());
                    if(object instanceof Manager)
                    {
                    Manager mng=(Manager)object;
                    info.setText(mng.display());
                    }
                    else 
                    {
                    	Employee emp=(Employee)object;
                    info.setText(emp.display());
                    }
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : seeBtn);
            }
        });

        employeeTable.getColumns().addAll(idCol, nameCol, dateCol, positionCol, salaryCol, actionCol);

        // ==== Info Display ====
        info = new Label("Click 'See' to view employee details.");
        //info.setWrapText(true);
        info.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 12px; -fx-text-fill: #444;");

        ScrollPane scroll = new ScrollPane(info);
        scroll.setPrefViewportHeight(220);
        scroll.setPrefViewportWidth(400);
        scroll.setStyle("-fx-background-color: white; -fx-border-color: #ccc; -fx-border-radius: 8px;");

        // ==== Buttons Add / Remove ====
        Button btnAddEmployee = StyledComponent.createAddButton("Add Employee");
        Button btnRemoveEmployee = StyledComponent.createRemoveButton("Remove");
        TextField removeBar = new TextField();
        removeBar.setPromptText("Remove by ID");
        removeBar.setPrefWidth(200);
        removeBar.setVisible(false);

        VBox leftControls = new VBox(12, btnAddEmployee, btnRemoveEmployee, removeBar);
        leftControls.setAlignment(Pos.TOP_LEFT);

        VBox rightInfo = new VBox(10, scroll);
        FlowPane bottomPane = new FlowPane(20, 20, leftControls, rightInfo);
        bottomPane.setPadding(new Insets(20, 0, 0, 0));

        // ==== Layout ====
        Button back = StyledComponent.createBackButton();
        VBox root = new VBox(10, title, searchBox, employeeTable, bottomPane, back);
        root.setPadding(new Insets(15));
        root.setStyle("-fx-background-color: #f9fafb;");

        // ==== Actions ====
        searchBar.setOnAction(e->EmployeeManagement.performSearch(searchSelect,searchBar, employeeTable));
        searchBtn.setOnAction(e -> EmployeeManagement.performSearch(searchSelect,searchBar, employeeTable));

        resetBtn.setOnAction(e -> {
            employeeTable.setItems(FXCollections.observableArrayList(employeeManagement.getEmployees().values()));
            employeeTable.refresh();
            searchBar.clear();
        });

        btnRemoveEmployee.setOnAction(e -> removeBar.setVisible(true));

        removeBar.setOnAction(e -> {
            String input = removeBar.getText().trim();
            if (!input.matches("\\d+")) return;

            int id = Integer.parseInt(input);
            if (employeeManagement.getEmployees().containsKey(id)) {
                employeeManagement.removeEmployee(id);
                employeeTable.setItems(FXCollections.observableArrayList(employeeManagement.getEmployees().values()));
                employeeTable.refresh();
                removeBar.clear();
            }
        });

        btnAddEmployee.setOnAction(e -> showAddEmployeeDialog(employeeManagement, employeeTable));

        back.setOnAction(e -> stage.setScene(Menu.managerMenu(stage)));

        Scene scene = new Scene(root, 900, 710);
        stage.setResizable(false);
        return scene;
    }

    private static Label info;

    private static void showAddEmployeeDialog(EmployeeManagement employeeManagement, TableView<Employee> employeeTable) {
        Stage dialog = new Stage();
        dialog.setTitle("Add New Employee");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        TextField nameField = new TextField();
        TextField positionField = new TextField();
        TextField addressField = new TextField();
        TextField startDateField = new TextField();
        startDateField.setPromptText("yyyy-MM-dd");
        TextField salaryField = new TextField();

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Position:"), 0, 1);
        grid.add(positionField, 1, 1);
        grid.add(new Label("Address:"), 0, 2);
        grid.add(addressField, 1, 2);
        grid.add(new Label("Start Date:"), 0, 3);
        grid.add(startDateField, 1, 3);
        grid.add(new Label("Salary:"), 0, 4);
        grid.add(salaryField, 1, 4);

        Button addButton = StyledComponent.createAddButton("Add");
        grid.add(addButton, 1, 5);

        addButton.setOnAction(event -> {
            try {
                String name = nameField.getText();
                String position = positionField.getText();
                String address = addressField.getText();
                LocalDate startDate = LocalDate.parse(startDateField.getText(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                double salary = Double.parseDouble(salaryField.getText().trim());

                if (name.isEmpty() || position.isEmpty() || address.isEmpty()) {
                    showAlert("Error", "All fields must be filled.");
                    return;
                }

                Employee newEmployee = new Employee(name, position, startDate, salary);
                employeeManagement.addEmployee(newEmployee);

                employeeTable.setItems(FXCollections.observableArrayList(employeeManagement.getEmployees().values()));
                employeeTable.refresh();
                dialog.close();
            } catch (NumberFormatException ex) {
                showAlert("Error", "Invalid salary format.");
            } catch (DateTimeParseException ex) {
                showAlert("Error", "Invalid date format. Use yyyy-MM-dd.");
            }
        });

        dialog.setScene(new Scene(grid));
        dialog.showAndWait();
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
