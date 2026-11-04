package GUI;

import customer.Customer;
import customer.CustomerManagement;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class RegisterController {

	private static Stage stage;

	@FXML
	private Button btnBack;

	@FXML
	private TextField tfPassword;

	@FXML
	private TextField tfPhone;

	@FXML
	private TextField tfUserName;

	@FXML
	private ImageView imgView;

	@FXML
	private TextField tfEmail;

	@FXML
	private TextField tfAccount;

	@FXML
	private Button btnRegister;

	@FXML
	void btnBackPressed(ActionEvent event) {
		try {
			FXMLLoader loader=new  FXMLLoader(Menu.class.getResource("/gui_fxml/Login.fxml"));
			LoginController loginController= new LoginController();
			loginController.setStage(stage);
			loader.setController(loginController);

			Parent root=loader.load();
			Scene scene= new Scene(root);
			stage.setTitle("Login");
			stage.setScene(scene);
			stage.centerOnScreen();
			stage.show();
			// Lặp lại setStage ở đây có thể không cần thiết nếu đã set trước đó, nhưng không gây hại
			loginController.setStage(stage);
		} catch(Exception exception) {
			exception.printStackTrace();
		}

	}

	@FXML
	void btnRegisterPressed(ActionEvent event) {
		String account=this.tfAccount.getText().trim();
		String userName = this.tfUserName.getText().trim();
		String email = this.tfEmail.getText().trim();
		String phone = this.tfPhone.getText().trim();
		String password = this.tfPassword.getText().trim();

		// Kiểm tra các trường bắt buộc không được rỗng
		if (userName.isEmpty() || email.isEmpty() || phone.isEmpty() || account.isEmpty() || password.isEmpty()) {
			showAlert("Lỗi Đăng Ký", "Vui lòng điền đầy đủ tất cả các thông tin.");
			return; // Dừng lại nếu có trường rỗng
		}

		boolean isDuplicate = false;
		for (Customer cus : CustomerManagement.getCustomers().values()) {
			if (cus.getAccount().trim().equals(account) ||
					cus.getPhoneNumber().trim().equals(phone) ||
					cus.getEmail().trim().equals(email)) {

				showAlert("Lỗi Đăng Ký", "Thông tin tài khoản, số điện thoại hoặc email đã tồn tại. Vui lòng kiểm tra lại.");
				isDuplicate = true;
				break;
			}
		}

		if (!isDuplicate) {
			// public Customer(String name, String email, String phoneNumber, String account, String password)
			Customer customer = new Customer(userName, email, phone, account, password);

			// Sử dụng CustomerManagement.addCustomer để thêm khách hàng
			if (CustomerManagement.addCustomer(customer)) {
				showAlert("Đăng Ký Thành Công", "Bạn đã đăng ký tài khoản thành công!");
				System.out.println("User registered: " + userName + " with ID: " + customer.getID());

				// Sau khi đăng ký thành công, quay lại màn hình Login
				returnToLoginScreen();

			} else {
				// Trường hợp này có thể xảy ra nếu ID tự động sinh ra trùng lặp hoặc có lỗi khác trong CustomerManagement.addCustomer
				showAlert("Lỗi Đăng Ký", "Không thể hoàn tất đăng ký. Vui lòng thử lại.");
			}
		}
		// System.out.println("register"); // Dòng này có thể xóa hoặc giữ lại để debug
	}

	// Phương thức trợ giúp để hiển thị Alert
	private void showAlert(String title, String message) {
		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(message);
		alert.showAndWait();
	}

	// Phương thức trợ giúp để quay lại màn hình Login
	private void returnToLoginScreen() {
		try {
			FXMLLoader loader = new FXMLLoader(Menu.class.getResource("/gui_fxml/Login.fxml"));
			LoginController loginController = new LoginController();
			loginController.setStage(stage);
			loader.setController(loginController);

			Parent root = loader.load();
			Scene scene = new Scene(root);
			stage.setTitle("Login");
			stage.setScene(scene);
			stage.centerOnScreen();
			stage.show();
			// Lặp lại setStage ở đây có thể không cần thiết nếu đã set trước đó, nhưng không gây hại
			loginController.setStage(stage);
		} catch(Exception exception) {
			exception.printStackTrace();
			showAlert("Lỗi", "Không thể quay lại màn hình đăng nhập.");
		}
	}

	@FXML
	public void initialize() {
		Image image = new Image("/product_image/BookStore.jpg");
		this.imgView.setImage(image);
	}

	public static Stage getStage() {
		return stage;
	}

	public static void setStage(Stage stage) {
		RegisterController.stage = stage;
	}
}