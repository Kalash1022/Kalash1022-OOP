package GUI;

import customer.*;
import product.*;
import order.*;
import javafx.application.*;
import javafx.scene.Scene;
import javafx.scene.control.*;//Button
import javafx.scene.*;
import javafx.stage.*;
import javafx.scene.layout.*;//cac Pane
public class TestGUI extends Application {
	public void start(Stage stage) {
		stage.setTitle("test GUI");
		stage.setScene(EmployeeManagementMenu.menu(stage));
		stage.show();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch(args);
	}

}
