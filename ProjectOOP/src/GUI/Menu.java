package GUI;

import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Menu {

	private static final String BUTTON_STYLE = "-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 16px; -fx-background-radius: 8px;";
	private static final String BUTTON_HOVER_STYLE = "-fx-background-color: #2980b9;";
	private static final String BACKGROUND_STYLE = "-fx-background-color: linear-gradient(to bottom, #ffffff, #ecf0f1);";

	public static Scene startMenu(Stage stage) {
		Label title = new Label("Welcome to Hust Book Store");
		title.setStyle(StyledComponent.TITLE_STYLE);

		Button btnManager = createStyledButton("Manager");
		Button btnEmployee = createStyledButton("Employee");
		Button btnCustomer = createStyledButton("Customer");

		btnManager.setOnAction(e -> stage.setScene(managerMenu(stage)));
		btnEmployee.setOnAction(e -> stage.setScene(employeeMenu(stage)));
		btnCustomer.setOnAction(e -> showLogin(stage));

		VBox menuBox = new VBox(20, title, btnManager, btnEmployee, btnCustomer);
		menuBox.setAlignment(Pos.CENTER);
		menuBox.setPadding(new Insets(30));
		menuBox.setStyle(BACKGROUND_STYLE);

		return new Scene(menuBox, 400, 500);
	}

	public static Scene managerMenu(Stage stage) {
		Label title = new Label("Manager Menu");
		title.setStyle(StyledComponent.TITLE_STYLE);

		Button btnManageOrder = createStyledButton("Manage Orders");
		Button btnManageProduct = createStyledButton("Manage Products");
		Button btnManageEmployee = createStyledButton("Manage Employees");
		Button btnManageCustomer = createStyledButton("Manage Customers");
		Button btnManageExpense = createStyledButton("Manage Expenses");
		Button btnStatistic = createStyledButton("Statistics");
		Button btnBack = createStyledButton("← Back");

		btnManageOrder.setOnAction(e -> stage.setScene(OrderManagementMenu.menu(stage, "manager")));
		btnManageProduct.setOnAction(e -> stage.setScene(ProductManagementMenu.menu(stage, "manager")));
		btnManageEmployee.setOnAction(e -> stage.setScene(EmployeeManagementMenu.menu(stage)));
		btnManageCustomer.setOnAction(e -> stage.setScene(CustomerManagementMenu.menu(stage, "manager")));
		btnManageExpense.setOnAction(e -> stage.setScene(ExpenseManagementMenu.menu(stage, "manager")));
		btnStatistic.setOnAction(e -> showStatisticMenu(stage));
		btnBack.setOnAction(e -> stage.setScene(startMenu(stage)));

		VBox menuBox = new VBox(15, title, btnManageOrder, btnManageProduct, btnManageEmployee, btnManageCustomer, btnManageExpense, btnStatistic, btnBack);
		menuBox.setAlignment(Pos.CENTER);
		menuBox.setPadding(new Insets(30));
		menuBox.setStyle(BACKGROUND_STYLE);

		return new Scene(menuBox, 400, 600);
	}

	public static Scene employeeMenu(Stage stage) {
		Label title = new Label("Employee Menu");
		title.setStyle(StyledComponent.TITLE_STYLE);

		Button btnManageOrder = createStyledButton("Manage Orders");
		Button btnManageProduct = createStyledButton("Manage Products");
		Button btnManageCustomer = createStyledButton("Manage Customers");
		Button btnBack = createStyledButton("← Back");

		btnManageOrder.setOnAction(e -> stage.setScene(OrderManagementMenu.menu(stage, "employee")));
		btnManageProduct.setOnAction(e -> stage.setScene(ProductManagementMenu.menu(stage, "employee")));
		btnManageCustomer.setOnAction(e -> stage.setScene(CustomerManagementMenu.menu(stage, "employee")));
		btnBack.setOnAction(e -> stage.setScene(startMenu(stage)));

		VBox menuBox = new VBox(15, title, btnManageOrder, btnManageProduct, btnManageCustomer, btnBack);
		menuBox.setAlignment(Pos.CENTER);
		menuBox.setPadding(new Insets(30));
		menuBox.setStyle(BACKGROUND_STYLE);

		return new Scene(menuBox, 400, 500);
	}

	private static void showLogin(Stage stage) {
		try {
			FXMLLoader loader = new FXMLLoader(Menu.class.getResource("/gui_fxml/Login.fxml"));
			LoginController loginController = new LoginController();
			loginController.setStage(stage);
			loader.setController(loginController);
			Parent root = loader.load();

			stage.setTitle("Login");
			stage.setScene(new Scene(root));
			stage.centerOnScreen();
			stage.show();
		} catch (Exception exception) {
			exception.printStackTrace();
		}
	}

	private static void showStatisticMenu(Stage stage) {
		try {
			FXMLLoader loader = new FXMLLoader(Menu.class.getResource("/gui_fxml/Revenue.fxml"));
			Parent root = loader.load();

			Button profitButton = (Button) root.lookup("#profitButton");
			Button salaryButton = (Button) root.lookup("#salaryButton");
			Button expenseButton = (Button) root.lookup("#expenseButton");

			profitButton.setOnAction(event -> openWindow("Profit.fxml", "Profit by Day"));
			salaryButton.setOnAction(event -> openWindow("Salary.fxml", "Calculate Salaries"));
			expenseButton.setOnAction(event -> openWindow("Expense.fxml", "Total Expenses"));

			Stage statisticStage = new Stage();
			statisticStage.setScene(new Scene(root));
			statisticStage.setTitle("Financial Statistics");
			statisticStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void openWindow(String fxmlFile, String title) {
		try {
			Parent root = FXMLLoader.load(Menu.class.getResource("/gui_fxml/" + fxmlFile));
			Stage newStage = new Stage();
			newStage.setScene(new Scene(root));
			newStage.setTitle(title);
			newStage.show();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	private static Button createStyledButton(String text) {
		Button button = new Button(text);
		button.setPrefWidth(250);
		button.setPrefHeight(40);
		button.setStyle(BUTTON_STYLE);
		button.setOnMouseEntered(e -> button.setStyle(BUTTON_STYLE + BUTTON_HOVER_STYLE));
		button.setOnMouseExited(e -> button.setStyle(BUTTON_STYLE));
		return button;
	}
}
