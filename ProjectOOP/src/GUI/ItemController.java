package GUI;

import customer.Cart;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import product.Product;
import product.ProductManagement;

import java.io.IOException;


public class ItemController {
	
	private final String ADD_BUTTUON_STYLE="-fx-background-color:#27ae60;-fx-text-fill: white; -fx-font-weight: bold;-fx-background-radius: 5;-fx-font-size:12;";
	private final String ADD_BUTTUON_HOVER_STYLE="-fx-background-color:#1c7742;-fx-text-fill: white; -fx-font-weight: bold;-fx-background-radius: 5;-fx-font-size:12;";
	 
	@FXML
    private ImageView imgViewProduct;
    @FXML
    private Button btnAddToCart;

    @FXML
    private Button btnDetail;

    @FXML
    private Label lblTitle;

    @FXML
    private Label lblCost;
    @FXML
    private Label lbQuantity;

    private Product product;
    @FXML
    void btnAddToCartClicked(ActionEvent event) {
    	if(CartController.getCart()!=null) {
    	
    	CartController.getCart().addProduct(this.product);
    	ProductManagement.updateItemAfterAddingToCart(product);
    	
    	if(ProductManagement.getProductsByTitle().containsKey(this.product.getName())) {
    		var remaining = ProductManagement.getProductsByTitle().get(this.product.getName());
    		Product newProduct = remaining.get(remaining.size() - 1);
    		int newQuantity= ProductManagement.getProductsByTitle().get(this.product.getName()).size();
    		this.setData(newProduct,newQuantity);
    		}else {
                // Ẩn item này nếu không còn sản phẩm
                this.lbQuantity.setText("0");
                this.btnAddToCart.setDisable(true);
            }
    	}
    }
    @FXML
    void btnAddEnter(MouseEvent event) {
    	this.btnAddToCart.setStyle(StyledComponent.ADD_TO_CART_BUTTON_HOVER_STYLE);
    }

    @FXML
    void btnAddExit(MouseEvent event) {
    	this.btnAddToCart.setStyle(StyledComponent.ADD_TO_CART_BUTTON_STYLE);
    }
    @FXML
    void btnDetailEnter(MouseEvent event) {
    	this.btnDetail.setStyle(StyledComponent.PRODUCT_DETAIL_BUTTON_HOVER_STYLE);
    }
    @FXML
    void btnDetailExit(MouseEvent event) {
    	this.btnDetail.setStyle(StyledComponent.PRODUCT_DETAIL_BUTTON_STYLE);
    }
    
    public void setData(Product product, int quantity) {
    	this.product=product;

    	this.imgViewProduct.setImage(this.product.getShape());
    	
    	this.imgViewProduct.setPreserveRatio(true);
    	this.lblTitle.setText(product.getName());
    	this.lblCost.setText(product.getSellPrice()+" $");
    	this.lbQuantity.setText(Integer.toString(quantity));
    	
        
    }
    @FXML
    void onDetailClicked(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/gui_fxml/ProductDetail.fxml"));
            Parent root = loader.load();

            ProductDetailController controller = loader.getController();
            controller.setProduct(product);

            Stage detailStage = new Stage();
            controller.setStage(detailStage);

            detailStage.setTitle("Chi tiết sản phẩm");
            detailStage.setScene(new Scene(root));
            detailStage.initModality(Modality.APPLICATION_MODAL);
            detailStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    

}



