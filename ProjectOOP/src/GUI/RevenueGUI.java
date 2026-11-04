package GUI;

import customer.CustomerManagement;
import employee.EmployeeManagement;
import expense.ExpenseManagement;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import order.OrderManagement;
import product.Product;
import product.ProductManagement;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

import customer.CustomerManagement;
import order.OrderManagement;
import product.ProductManagement;
import expense.ExpenseManagement;

public class RevenueGUI extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/gui_fxml/Revenue.fxml"));
        Parent root = loader.load();

        // 3. Khởi tạo dữ liệu mẫu theo thứ tự phụ thuộc:
        // a. Sản phẩm và Khách hàng (không phụ thuộc ai)
        new ProductManagement();    // Constructor này sẽ gọi ProductData.getSampleProducts()
        new CustomerManagement();   // Constructor này sẽ thêm Customer mẫu

        // b. Đơn hàng (phụ thuộc vào Sản phẩm và Khách hàng)
        OrderManagement.createSampleOrdersFromRealData();

        // c. Chi phí (độc lập hoặc phụ thuộc vào logic của bạn)
        ExpenseManagement.createSampleExpenses();

        // Lấy các nút từ FXML
        Button profitButton = (Button) root.lookup("#profitButton");
        Button salaryButton = (Button) root.lookup("#salaryButton");
        Button expenseButton = (Button) root.lookup("#expenseButton");

        profitButton.setOnAction(e -> openWindow("Profit.fxml", "Tính doanh thu theo ngày"));
        salaryButton.setOnAction(e -> openWindow("Salary.fxml", "Tính lương nhân viên/quản lý"));
        expenseButton.setOnAction(e -> openWindow("Expense.fxml", "Tính tổng chi phí"));

        stage.setScene(new Scene(root));
        stage.setTitle("Quản lý chỉ số tài chính");
        stage.show();
    }

    private void openWindow(String fxmlFile, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/gui_fxml/" + fxmlFile));
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
    	EmployeeManagement.createSampleEmployees();
    	ProductManagement.createSampleData();
    	CustomerManagement.createSampleData();
    	
    	OrderManagement.createSampleOrdersFromRealData();
    	ExpenseManagement.createSampleExpenses();
    	
        launch(args);
    }
}
