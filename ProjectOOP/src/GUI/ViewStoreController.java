package GUI;

import java.io.IOException;

import customer.Customer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import product.Product;
import product.ProductManagement;

public class ViewStoreController {
	private static ProductManagement productManagement;
	private static Stage stage;
	private Customer customer;

	@FXML
	private GridPane gridPane;

	@FXML
	private Button btnBack;

	@FXML
	private TextField searchField;

	@FXML
	private Button btnSearch;

	@FXML
	private Button btnReset;

	@FXML
	void btnBackPressed(ActionEvent event) {
		stage.setScene(Menu.startMenu(stage));
		stage.centerOnScreen();
	}

	@FXML
	void btnViewCartPressed(ActionEvent event) {
		try {
			FXMLLoader cartLoader = new FXMLLoader(getClass().getResource("/gui_fxml/Cart.fxml"));
			CartController cartController = new CartController(this.customer.getCart(), this.customer);
			cartLoader.setController(cartController);
			Parent root = cartLoader.load();
			Scene scene = new Scene(root);
			stage.setTitle("Cart");
			stage.setScene(scene);
			stage.show();
			CartController.setStage(stage);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@FXML
	void handleSearch(ActionEvent event) {
		String keyword = searchField.getText().trim().toLowerCase();
		if (keyword.isEmpty()) return;

		gridPane.getChildren().clear();

		final String ITEM_FXML_FILE_PATH = "/gui_fxml/Item.fxml";
		int column = 0;
		int row = 1;

		for (Product p : productManagement.getUniqueProducts().keySet()) {
			if (p.getName().toLowerCase().contains(keyword)) {
				try {
					FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(ITEM_FXML_FILE_PATH));
					ItemController itemController = new ItemController();
					fxmlLoader.setController(itemController);
					AnchorPane anchorPane = fxmlLoader.load();
					itemController.setData(p, productManagement.getUniqueProducts().get(p));
					if (column == 3) {
						column = 0;
						row++;
					}
					gridPane.add(anchorPane, column++, row);
					GridPane.setMargin(anchorPane, new Insets(20, 10, 10, 10));
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	@FXML
	void handleResetSearch(ActionEvent event) {
		searchField.clear();
		gridPane.getChildren().clear();
		loadAllProducts();
	}

	public void initialize() {
		CartController.setCart(this.customer.getCart());
		loadAllProducts();
	}

	private void loadAllProducts() {
		final String ITEM_FXML_FILE_PATH = "/gui_fxml/Item.fxml";
		int column = 0;
		int row = 1;

		for (Product p : productManagement.getUniqueProducts().keySet()) {
			try {
				FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(ITEM_FXML_FILE_PATH));
				ItemController itemController = new ItemController();
				fxmlLoader.setController(itemController);
				AnchorPane anchorPane = fxmlLoader.load();
				itemController.setData(p, productManagement.getUniqueProducts().get(p));
				if (column == 3) {
					column = 0;
					row++;
				}
				gridPane.add(anchorPane, column++, row);
				GridPane.setMargin(anchorPane, new Insets(20, 10, 10, 10));
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public ViewStoreController(ProductManagement productManagement, Customer customer) {
		ViewStoreController.productManagement = productManagement;
		this.customer = customer;
	}

	public ViewStoreController() {
		ViewStoreController.productManagement = new ProductManagement();
	}

	public static ProductManagement getProductManagement() {
		return productManagement;
	}

	public static void setproductManagement(ProductManagement productManagement) {
		ViewStoreController.productManagement = productManagement;
	}

	public static Stage getStage() {
		return stage;
	}

	public static void setStage(Stage stage) {
		ViewStoreController.stage = stage;
	}
}
