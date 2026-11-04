package expense;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ExpenseManagement {
	private static LinkedHashMap<Integer, Expense> expenses = new LinkedHashMap<>();

	// Tạo dữ liệu mẫu static
	public static void createSampleExpenses() {
		Expense.setNbID(100); // reset id bắt đầu
		expenses.clear();

		// Thêm 6 dữ liệu mẫu giống bạn muốn
		addExpense(new Expense("Nhập sách", LocalDate.of(2025, 1, 10), 150000));
		addExpense(new Expense("Nhập văn phòng phẩm", LocalDate.of(2025, 2, 5), 75000));
		addExpense(new Expense("Chi phí thuê mặt bằng", LocalDate.of(2025, 3, 1), 500000));
		addExpense(new Expense("Chi phí điện nước", LocalDate.of(2025, 3, 15), 120000));
		addExpense(new Expense("Lương nhân viên", LocalDate.of(2025, 4, 1), 700000));
		addExpense(new Expense("Chi phí bảo trì", LocalDate.of(2025, 4, 18), 300000));
	}
	
    public static void performSearch(ComboBox<String> searchType, TextField searchBar, ExpenseManagement expenseManagement, TableView<Expense> table) {
        String keyword = searchBar.getText().trim().toLowerCase();
        ObservableList<Expense> filtered = FXCollections.observableArrayList();

        for (Expense exp : expenseManagement.getExpenses().values()) {
            boolean match = switch (searchType.getValue()) {
                case "ID" -> String.valueOf(exp.getID()).equalsIgnoreCase(keyword);
                case "Expense name" -> exp.getExpenseType().toLowerCase().contains(keyword);
                case "Date" -> exp.getPaidDate().toString().contains(keyword);
                default -> false;
            };
            if (match) filtered.add(exp);
        }
        table.setItems(filtered);
    }

	public static boolean addExpense(Expense e) {
		if (e == null || expenses.containsKey(e.getID())) return false;
		expenses.put(e.getID(), e);
		return true;
	}

	public static boolean removeExpense(int ID) {
		if (!expenses.containsKey(ID)) return false;
		expenses.remove(ID);
		return true;
	}

	public static LinkedHashMap<Integer, Expense> getExpenses() {
		return expenses;
	}

	public static void setExpenses(Map<Integer, Expense> newExpenses) {
		expenses = new LinkedHashMap<>(newExpenses);
	}
	// Phương thức tính tổng chi phí trong khoảng thời gian
	public static double calculateTotalExpense(LocalDate start, LocalDate end) {
		double total = 0;
		for (Expense e : expenses.values()) {
			LocalDate d = e.getPaidDate(); // Dùng paidDate thay vì getDate()
			if ((d.isEqual(start) || d.isAfter(start)) && (d.isEqual(end) || d.isBefore(end))) {
				total += e.getTotal();  // Dùng getTotal()
			}
		}
		return total;
	}
}
