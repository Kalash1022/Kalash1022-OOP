package GUI;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import expense.Expense;
import expense.ExpenseManagement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseController {

    @FXML private TableView<Expense> expenseTable;
    @FXML private TableColumn<Expense, Integer> idColumn;
    @FXML private TableColumn<Expense, String> typeColumn;
    @FXML private TableColumn<Expense, LocalDate> dateColumn;
    @FXML private TableColumn<Expense, Double> totalColumn;
    @FXML private Button calcButton;
    @FXML private Label resultLabel;

    private List<Expense> expenses;

    @FXML
    private void initialize() {
        // Tạo dữ liệu mẫu (chỉ gọi 1 lần)
        ExpenseManagement.createSampleExpenses();

        // Lấy dữ liệu từ ExpenseManagement
        expenses = new ArrayList<>(ExpenseManagement.getExpenses().values());

        // Thiết lập cột cho bảng
        idColumn.setCellValueFactory(new PropertyValueFactory<>("ID"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("expenseType"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("paidDate"));
        totalColumn.setCellValueFactory(new PropertyValueFactory<>("total"));

        // Hiển thị dữ liệu trong bảng
        ObservableList<Expense> data = FXCollections.observableArrayList(expenses);
        expenseTable.setItems(data);

        // Xử lý sự kiện nút tính tổng chi phí
        if (calcButton != null) {
            calcButton.setOnAction(e -> calculateTotal());
        }
    }

    private void calculateTotal() {
        double totalExpense = expenses.stream()
                .mapToDouble(Expense::getTotal)
                .sum();

        if (resultLabel != null) {
            String formatted = String.format("%,.0f VNĐ", totalExpense);
            resultLabel.setText("Tổng chi phí: " + formatted);
        }
    }
}
