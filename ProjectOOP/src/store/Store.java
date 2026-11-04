package store;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

import GUI.Menu;
import customer.CustomerManagement;
import employee.EmployeeManagement;
import expense.ExpenseManagement;
import javafx.application.*;
import javafx.scene.control.*;//Button
import javafx.scene.image.Image;
import javafx.scene.*;
import javafx.stage.*;
import order.OrderManagement;
import product.Book;
import product.Product;
import product.ProductManagement;
import javafx.scene.layout.*;//cac Pane
public class Store extends Application {
	public void start(Stage stage) {
		
		EmployeeManagement.createSampleEmployees();
		ProductManagement.createSampleData();
		
    	CustomerManagement.createSampleData();
    	
    	OrderManagement.createSampleOrdersFromRealData();
    	ExpenseManagement.createSampleExpenses();
    
    	
    	
		stage.setTitle("test GUI");
		stage.setScene(Menu.startMenu(stage));
		stage.centerOnScreen();
		stage.show();
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		launch(args);
	}
}
