package customer;

import java.util.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CustomerManagement {


	private static Map<Integer, Customer> customers = new LinkedHashMap<>();

	public CustomerManagement() {
		// Reset ID khách hàng
		//Customer.setNbID(0);
		// Thêm dữ liệu thật mẫu
		//addRealSampleData();
	}

	public static void createSampleData() {
		Customer c1 = new Customer("Nguyen Van A", "nguyenvana@gmail.com", "0123456789", "nguyenvana", "pass123");
		Customer c2 = new Customer("Tran Thi B", "tranthib@example.com", "0987654321", "tranthib", "123pass");
		Customer c3 = new Customer("Le Van C", "levanc@yahoo.com", "0912345678", "levanc", "abc123");
		Customer c4 = new Customer("Pham Thi D", "phamthid@hotmail.com", "0909876543", "phamthid", "password");
		Customer c5 = new Customer("Hoang Van E", "hoangvane@outlook.com", "0934567890", "hoangvane", "mypassword");

		customers.put(c1.getID(), c1);
		customers.put(c2.getID(), c2);
		customers.put(c3.getID(), c3);
		customers.put(c4.getID(), c4);
		customers.put(c5.getID(), c5);
	}

	public static Map<Integer, Customer> getCustomers() {
		return customers;
	}

	public static void setCustomers(Map<Integer, Customer> customers) {
		CustomerManagement.customers = new LinkedHashMap<>(customers);
	}
	public static void performSearch(ComboBox<String> searchType, TextField searchBar, TableView<Customer> table) {
        String keyword = searchBar.getText().trim().toLowerCase();
        ObservableList<Customer> filtered = FXCollections.observableArrayList();

        for (Customer c : CustomerManagement.getCustomers().values()) {
            boolean match = switch (searchType.getValue()) {
                case "ID" -> String.valueOf(c.getID()).equalsIgnoreCase(keyword);
                case "Name" -> c.getName().toLowerCase().contains(keyword);
                case "Email" -> c.getEmail().toLowerCase().contains(keyword);
                case "Phone Number" -> c.getPhoneNumber().toLowerCase().contains(keyword);
                default -> false;
            };
            if (match) filtered.add(c);
        }
        table.setItems(filtered);
    }

	public static boolean removeCustomer(int id) {
		if (!customers.containsKey(id)) {
			return false;
		}
		customers.remove(id);
		return true;
	}
	public static boolean addCustomer(Customer customer) {
		if (customer == null) {
			System.err.println("Cannot add null customer.");
			return false;
		}
		if (customers.containsKey(customer.getID())) {
			System.err.println("Customer with ID " + customer.getID() + " already exists.");
			return false;
		}
		customers.put(customer.getID(), customer);
		return true;
	}
}

