package order;

import java.time.LocalDate;
import java.util.*;

import customer.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import product.*;

public class OrderManagement {
	private static Map<Integer, Order> orders = new LinkedHashMap<>();

	public OrderManagement() {

		// Không tạo dữ liệu mẫu tại đây để tránh lỗi gọi trước khi load product/customer
	}

	// Gọi sau khi tạo ProductManagement & CustomerManagement
	public static void createSampleOrdersFromRealData() {
		
		if (!orders.isEmpty()) return; // tránh tạo lại nếu đã có

		Order.setNbID(100000);
		
		Map<Integer, Product> allProducts = ProductManagement.getProducts();
		Map<Integer, Customer> allCustomers = CustomerManagement.getCustomers();

		// Nhóm sản phẩm theo tên
		Map<String, ArrayList<Product>> productsGrouped = new LinkedHashMap<>();
		for (Product p : allProducts.values()) {
			productsGrouped.computeIfAbsent(p.getName(), k -> new ArrayList<>()).add(p);
		}

		int count = 0;
		System.out.print("ok");
		for (Customer c : allCustomers.values()) {
			if (count >= 10) break;
			
			// Clone map sản phẩm
			Map<String, ArrayList<Product>> orderProducts = new LinkedHashMap<>();
			for (Map.Entry<String, ArrayList<Product>> entry : productsGrouped.entrySet()) {
				orderProducts.put(entry.getKey(), new ArrayList<>(entry.getValue()));
				
			}

			Order o = new Order(c, orderProducts, 0, "Address " + count, "online");

			// ✅ Set ngày tạo đơn khác nhau (tăng dần)
			LocalDate orderDate = LocalDate.of(2024, 1, 5 + count); // từ 5/1 đến 14/1
			o.setOrderDate(orderDate);

			o.setTotalAmount(o.calTotal());
			orders.put(o.getID(), o);
			count++;
			
		}
	}



	public static Map<Integer, Order> getOrders() {
		return orders;
	}

	public static void setOrders(Map<Integer, Order> orders) {
		OrderManagement.orders = new LinkedHashMap<>(orders);
	}
	public static double calculateTotalAmountByDateRange(LocalDate start, LocalDate end) {
		double total = 0;
		for (Order order : getOrders().values()) {
			LocalDate orderDate = order.getOrderDate();
			if (orderDate != null &&
					(orderDate.isEqual(start) || orderDate.isAfter(start)) &&
					(orderDate.isEqual(end) || orderDate.isBefore(end))) {
				total += order.getTotalAmount();
			}
		}
		return total;
	}
	public static void performSearch(ComboBox<String> searchType, TextField searchBar, TableView<Order> table) {
        String keyword = searchBar.getText().trim().toLowerCase();
        ObservableList<Order> filtered = FXCollections.observableArrayList();

        for (Order order : OrderManagement.getOrders().values()) {
            boolean match = switch (searchType.getValue()) {
                case "ID" -> String.valueOf(order.getID()).equalsIgnoreCase(keyword);
                case "Customer name" -> order.getCustomer().getName().trim().toLowerCase().contains(keyword);
                case "Date" -> order.getOrderDate().toString().toLowerCase().contains(keyword);
                
                default -> false;
            };
            if (match) filtered.add(order);
        }
        table.setItems(filtered);
    }
	public static boolean removeOrder(int ID) {
		if (orders.containsKey(ID)) {
			orders.remove(ID);
			return true;
		}
		return false;
	}

	public boolean addOrder(Order order) { // Changed to non-static and returns boolean
		if (order != null && !orders.containsKey(order.getID())) {
			orders.put(order.getID(), order);
			return true;
		}
		return false; // Order is null or ID already exists
	}
	public static Order findOrderById(int id) {
		return orders.get(id);
	}

	public static boolean updateOrder(Order order) {
		if (order != null && orders.containsKey(order.getID())) {
			orders.put(order.getID(), order);
			return true;
		}
		return false;
	}
}
