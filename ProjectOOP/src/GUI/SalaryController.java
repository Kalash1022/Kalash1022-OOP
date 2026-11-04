package GUI;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import employee.Employee;
import employee.EmployeeManagement;

import java.util.ArrayList;
import java.util.List;

public class SalaryController {
    @FXML private ComboBox<Employee> employeeComboBox;
    @FXML private Button calcButton;
    @FXML private Label salaryLabel;

    private List<Employee> employees;

    @FXML
    private void initialize() {
        // Tạo dữ liệu mẫu trước (nếu chưa tạo)
        EmployeeManagement.createSampleEmployees();

        // Lấy dữ liệu từ EmployeeManagement
        employees = new ArrayList<>(EmployeeManagement.getEmployees().values());

        employeeComboBox.getItems().clear();
        employeeComboBox.getItems().addAll(employees);

        // Hiển thị tên trong ComboBox
        employeeComboBox.setCellFactory(cb -> new ListCell<>() {
            @Override
            protected void updateItem(Employee emp, boolean empty) {
                super.updateItem(emp, empty);
                setText(empty || emp == null ? "" : emp.getName());
            }
        });

        employeeComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Employee emp, boolean empty) {
                super.updateItem(emp, empty);
                setText(empty || emp == null ? "" : emp.getName());
            }
        });

        // Xử lý nút tính lương
        calcButton.setOnAction(e -> {
            Employee selected = employeeComboBox.getValue();
            if (selected != null) {
                double salary = selected.calSalary();
                salaryLabel.setText("Lương: " + String.format("%,.0f VND", salary));
            } else {
                salaryLabel.setText("Vui lòng chọn nhân viên!");
            }
        });
    }
}

