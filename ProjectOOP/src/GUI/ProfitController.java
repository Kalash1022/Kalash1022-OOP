package GUI;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Locale;

import expense.ExpenseManagement;
import profit.ProfitManagement;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import order.OrderManagement;

public class ProfitController {

    @FXML
    private TextField startDateField;

    @FXML
    private TextField endDateField;

    @FXML
    private Button calcButton;

    // Ánh xạ các Label mới từ FXML
    @FXML
    private Label revenueLabel;
    @FXML
    private Label expenseLabel;
    @FXML
    private Label profitLabel;

    // Đổi tên resultLabel thành statusLabel để hiển thị thông báo trạng thái/lỗi
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
    	OrderManagement.createSampleOrdersFromRealData();
    	ExpenseManagement.createSampleExpenses();
    	calcButton.setOnAction(e -> calculateProfit());
        
    }

    private void calculateProfit() {
        // Xóa kết quả và thông báo lỗi cũ mỗi khi tính toán lại
        clearResultLabels();
        statusLabel.setText("");

        String startStr = startDateField.getText().trim();
        String endStr = endDateField.getText().trim();

        if (startStr.isEmpty() || endStr.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Thiếu thông tin", "Vui lòng nhập đầy đủ ngày bắt đầu và ngày kết thúc.");
            statusLabel.setText("Vui lòng nhập ngày!");
            return;
        }

        try {
            LocalDate startDate = LocalDate.parse(startStr);
            LocalDate endDate = LocalDate.parse(endStr);

            if (endDate.isBefore(startDate)) {
                showAlert(Alert.AlertType.WARNING, "Lỗi ngày tháng", "Ngày kết thúc phải là ngày sau hoặc cùng ngày với ngày bắt đầu.");
                statusLabel.setText("Ngày kết thúc phải sau ngày bắt đầu!");
                return;
            }

            double totalRevenue = ProfitManagement.calculateTotalRevenue(startDate, endDate);
            double totalExpense = ProfitManagement.calculateTotalCost(startDate, endDate);
            double profit = ProfitManagement.calculateProfit(startDate, endDate);
            

            // Cập nhật từng Label riêng biệt
            // Sử dụng Locale.getDefault() để định dạng số phù hợp với hệ thống
            Locale currentLocale = Locale.getDefault(); // Hoặc Locale.forLanguageTag("vi-VN");
            revenueLabel.setText(String.format(currentLocale, "Tổng doanh thu: %,.0f VNĐ", totalRevenue));
            expenseLabel.setText(String.format(currentLocale, "Tổng chi phí: %,.0f VNĐ", totalExpense));
            profitLabel.setText(String.format(currentLocale, "Lợi nhuận: %,.0f VNĐ", profit));

            statusLabel.setText("Tính toán thành công!");
            statusLabel.setTextFill(javafx.scene.paint.Color.GREEN);


        } catch (DateTimeParseException ex) {
            showAlert(Alert.AlertType.ERROR, "Lỗi định dạng ngày", "Định dạng ngày không hợp lệ.", "Vui lòng nhập ngày theo định dạng YYYY-MM-DD.");
            statusLabel.setText("Định dạng ngày không hợp lệ!");
            statusLabel.setTextFill(javafx.scene.paint.Color.RED);
        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Lỗi hệ thống", "Đã xảy ra lỗi không mong muốn.", "Chi tiết lỗi: " + ex.getMessage());
            statusLabel.setText("Lỗi xảy ra!");
            statusLabel.setTextFill(javafx.scene.paint.Color.RED);
        }
        
    }

    /**
     * Phương thức trợ giúp để hiển thị hộp thoại cảnh báo/lỗi.
     * @param type Kiểu Alert (WARNING, ERROR, INFORMATION, etc.)
     * @param title Tiêu đề hộp thoại
     * @param header Tiêu đề phụ (có thể là null)
     * @param content Nội dung chính của thông báo
     */
    private void showAlert(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    /**
     * Phương thức trợ giúp overload cho showAlert nếu chỉ có tiêu đề và nội dung.
     */
    private void showAlert(Alert.AlertType type, String title, String content) {
        showAlert(type, title, null, content);
    }

    // Phương thức để xóa/reset các nhãn kết quả
    private void clearResultLabels() {
        revenueLabel.setText("Tổng doanh thu: 0.00 VNĐ");
        expenseLabel.setText("Tổng chi phí: 0.00 VNĐ");
        profitLabel.setText("Lợi nhuận: 0.00 VNĐ");
    }
}