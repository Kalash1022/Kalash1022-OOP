package GUI;

import customer.Customer;
import customer.CustomerManagement;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import product.ProductManagement;

public class LoginController {
	private static Stage stage;// de luu stage chinh

    @FXML
    private Button btnBack;

    @FXML
    private Button btnLogin;
    @FXML
    private Button btnRegister;

    @FXML
    private PasswordField pfPassword;

    @FXML
    private ImageView imgView;

    @FXML
    private TextField tfAccount;

    @FXML
    void btnBackPressed(ActionEvent event) {
    	LoginController.getStage().setScene(Menu.startMenu(LoginController.stage));
    }

    @FXML
    void btnLoginPressed(ActionEvent event) {
    	String account=this.tfAccount.getText();
    	String password=this.pfPassword.getText();
    		for(Customer cus:CustomerManagement.getCustomers().values()) {
    			if(cus.getAccount().trim().equals(account.trim())&&cus.getPassword().trim().equals(password.trim())) {
    	try {
		FXMLLoader loader=new  FXMLLoader(Menu.class.getResource("/gui_fxml/Store.fxml"));
		ViewStoreController viewStoreController= new ViewStoreController(new ProductManagement(),cus);
		viewStoreController.setStage(stage);
		loader.setController(viewStoreController);
		
		Parent root=loader.load();
		Scene scene= new Scene(root);
		stage.setTitle("View Store");
		stage.setScene(scene);
		stage.centerOnScreen();
		stage.show();
		viewStoreController.setStage(stage);
		return;
		} catch(Exception exception) {
			exception.printStackTrace();
		}
    	
    }
    		}	
		new Alert(Alert.AlertType.WARNING, "Tên đăng nhập hoặc mật khẩu không đúng.").showAndWait();
    }

    @FXML
    void btnRegisterPressed(ActionEvent event) {
    	try {
    		FXMLLoader registerLoader= new FXMLLoader(getClass().getResource("/gui_fxml/Register.fxml"));
    		RegisterController regController= new RegisterController();
    		regController.setStage(stage);
    		registerLoader.setController(regController);
    		Parent registerRoot= registerLoader.load();
    		Scene scene= new Scene(registerRoot);
    		stage.setScene(scene);
    		stage.centerOnScreen();
    	} catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    }
    
    public void initialize() {
    	Image image = new Image("/product_image/BookStore.jpg");
    	this.imgView.setImage(image);
    }

	public static Stage getStage() {
		return stage;
	}

	public static void setStage(Stage stage) {
		LoginController.stage = stage;
	}

}
