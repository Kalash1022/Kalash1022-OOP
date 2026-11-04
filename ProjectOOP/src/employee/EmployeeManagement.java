package employee;

import java.time.LocalDate;
import java.util.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import product.Product;
import product.ProductManagement;

public class EmployeeManagement {
	private static LinkedHashMap<Integer, Employee> employees = new LinkedHashMap<>();

	// Tạo dữ liệu mẫu
	public static void createSampleEmployees() {
		Employee.setNbID(1000); // Đặt ID bắt đầu (nếu muốn)

		employees.put(1, new Employee("Nguyen Van A", "Developer", LocalDate.of(2022, 1, 15), 1500000));
		employees.put(2, new Employee("Tran Thi B", "Tester", LocalDate.of(2021, 3, 10), 1200000));
		employees.put(3, new Manager("Le Van C", "Manager", LocalDate.of(2020, 6, 5), 2000000,80000));
		employees.put(4, new Employee("Pham Thi D", "HR", LocalDate.of(2023, 2, 20), 1100000));
		employees.put(5, new Employee("Hoang Van E", "Support", LocalDate.of(2021, 8, 1), 1000000));
	}
	// --- KẾT THÚC KHỐI KHỞI TẠO STATIC ---
	
	 public static void performSearch(ComboBox<String> searchType, TextField searchBar, TableView<Employee> table) {
	        String keyword = searchBar.getText().trim().toLowerCase();
	        ObservableList<Employee> filtered = FXCollections.observableArrayList();

	        for (Employee employee : EmployeeManagement.getEmployees().values()) {
	            boolean match = switch (searchType.getValue()) {
	                case "ID" -> String.valueOf(employee.getID()).equalsIgnoreCase(keyword);
	                case "Employee name" -> employee.getName().trim().toLowerCase().contains(keyword);
	                case "Position" -> employee.getPosition().trim().equalsIgnoreCase(keyword);
	                case "Start Date" -> String.valueOf(employee.getStartDate()).contains(keyword);
	                default -> false;
	            };
	            if (match) filtered.add(employee);
	        }
	        table.setItems(filtered);
	    }

	// Phương thức thêm nhân viên (static)
	public static boolean addEmployee(Employee e) {
		// Kiểm tra e có null không và ID có trùng không
		if (e == null || employees.containsKey(e.getID())) {
			return false;
		}
		employees.put(e.getID(), e);
		return true;
	}

	// Phương thức xóa nhân viên (static)
	public static boolean removeEmployee(int ID) {
		if (!employees.containsKey(ID)) {
			return false;
		}
		employees.remove(ID);
		return true;
	}

	// Constructor trống hoặc không cần thiết (vì đã có khối static)
	public EmployeeManagement() {
		// Có thể để trống hoặc xóa hoàn toàn nếu không cần khởi tạo instance nào
	}

	// Phương thức lấy tất cả nhân viên
	public static LinkedHashMap<Integer, Employee> getEmployees() {
		return employees;
	}

	// Phương thức đặt lại danh sách nhân viên
	public static void setEmployees(LinkedHashMap<Integer, Employee> newEmployees) {
		EmployeeManagement.employees = new LinkedHashMap<>(newEmployees);
	}
}
