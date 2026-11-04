package GUI;



import customer.Cart;
import customer.Customer;
//import hust.soict.dsai.aims.screen.customer.controller.CartController;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import product.Product;
import product.ProductManagement;

public class CartController {

	private static Cart cart;
	private Customer customer;
	private ObservableList<Product> filterCart= FXCollections.observableArrayList();
	private static Stage stage;
	public CartController(Cart cart,Customer cus) {
		if(cart!=null)
		CartController.cart=cart;
		else System.out.println("Loi cart cua khach null");
		this.customer=cus;
	}
	@FXML
    private TextField tfAddress;
	

	@FXML
    private Label lbTotal;

    @FXML
    private Button btnPlaceOrder;
    @FXML
    private RadioButton radioBtnFilterId;

    @FXML
    private RadioButton radioBtnFilterTitle;
    @FXML
    private TextField tfFilter;
    @FXML
    private TableColumn<Product, Integer> colProductId;

    @FXML
    private Label costLabel;

    @FXML
    private TableView<Product> tblProduct;

    @FXML
    private TableColumn<Product, Double> colProductCost;

    @FXML
    private Button btnViewStore;

    @FXML
    private ToggleGroup filterCategory;


    @FXML
    private Button btnRemove;
    //@FXML
    //private Button btnPlay;

    @FXML
    private TableColumn<Product, String> colProductTitle;

    @FXML
    private TableColumn<Product, String> colProductCategory;

   /* @FXML
    void btnPlayPressed(ActionEvent event) {

    }*/


    @FXML
    void btnRemovePressed(ActionEvent event) {
    	Product removeProduct=this.tblProduct.getSelectionModel().getSelectedItem();
    	this.cart.removeProduct(removeProduct);
    	if(this.filterCart.contains(removeProduct))
    		this.filterCart.remove(removeProduct);
    	ProductManagement.addProduct(removeProduct);
    	this.tblProduct.refresh();
    	this.lbTotal.setText(CartController.getCart().totalCost()+" $");
    }


    @FXML
     public void initialize() {
    	this.stage=ViewStoreController.getStage();
    	stage.centerOnScreen();
    	//setCellValueFactory(cellData-> new SimpleIntegerProperty(cellData.getValue().getID()).asObject());
        colProductId.setCellValueFactory(
        new PropertyValueFactory<Product, Integer>("ID"));
        colProductTitle.setCellValueFactory(
        new PropertyValueFactory<Product, String>("name"));
        colProductCategory.setCellValueFactory(
        new PropertyValueFactory<Product, String>("category"));
        colProductCost.setCellValueFactory(
        new PropertyValueFactory<Product, Double>("sellPrice"));
        if(cart.getItemsOrdered() != null )
        tblProduct.setItems(cart.getItemsOrdered());

        this.lbTotal.setText(CartController.getCart().totalCost()+" $");

        //btnPlay.setVisible(false);
        tblProduct.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                updateButtonBar(newValue);
            } else {
                // Nếu cần xử lý khi không chọn gì (ví dụ clear button)
                btnRemove.setVisible(false);
                // btnPlay.setVisible(false);
            }
        });

        tblProduct.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Product>() {
        @Override
        public void changed(ObservableValue<? extends Product> observable, Product oldValue, Product newValue) {

        	if (newValue != null) {
                updateButtonBar(newValue);
            } else {
                // Nếu cần xử lý khi không chọn gì (ví dụ clear button)
                btnRemove.setVisible(false);
               // btnPlay.setVisible(false);
            }
        }

        });
     }
  public void showFilteredMedia(String newValue){

    	if(this.filterCategory.getSelectedToggle()==this.radioBtnFilterTitle) {
    		this.filterCart=CartController.cart.filterByTitle(newValue);
    	 this.tblProduct.setItems(this.filterCart);
    	 this.tblProduct.refresh();
    	}
    	else {
    		this.filterCart=CartController.cart.filterById(newValue);
        	 this.tblProduct.setItems(this.filterCart);
        	 this.tblProduct.refresh();
        }
    }
    void updateButtonBar(Product product) {
        if (product == null) {
            //btnPlay.setVisible(false);
            btnRemove.setVisible(false);
        }
        else {
            btnRemove.setVisible(true);
            }
        }
    @FXML
    void btnViewStorePressed(ActionEvent event) {
    	try {
    		FXMLLoader viewStoreLoader= new FXMLLoader(getClass().getResource("/gui_fxml/Store.fxml"));
    		ViewStoreController viewStoreController= new ViewStoreController(ViewStoreController.getProductManagement(),this.customer);
    		viewStoreLoader.setController(viewStoreController);
    		Parent root =viewStoreLoader.load();
    		Scene scene= new Scene(root);
    		this.stage.setTitle("Store");
    		this.stage.setScene(scene);
    		this.stage.show();
    	}catch(Exception e) {
    		e.printStackTrace();
    	}

    }

    @FXML
    void btnPlaceOrderPressed(ActionEvent event) {
    	if(this.tfAddress.getText().trim().isEmpty()) {
    		Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setHeaderText(null);
	        alert.setContentText("địa chỉ cần được nhập");
	        alert.show();
    	}
    	else {
    		this.customer.placeOrder(this.tfAddress.getText().trim());
    		this.tblProduct.refresh();
    		this.lbTotal.setText("0 $");
    		Alert alert = new Alert(Alert.AlertType.INFORMATION);
			alert.setHeaderText(null);
	        alert.setContentText("Đặt hàng thành công");
	        alert.show();
    	}
    }
	public static Cart getCart() {
		if(CartController.cart!=null)
		return cart;
		else {
			CartController.cart= new Cart();
			return CartController.cart;
		}

	}
	public static void setCart(Cart cart) {
		CartController.cart = cart;
	}
	public static Stage getStage() {
		return stage;
	}
	public static void setStage(Stage stage) {
		CartController.stage = stage;
	}

}

