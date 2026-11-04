package customer;

import order.*;
import product.Product;

import java.time.*;
import java.util.*;
public class Customer {

	public Customer(String name, String email, String phoneNumber, String account, String password) {
		super();
		Customer.nbID++;
		this.ID=Customer.nbID;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.account = account;
		this.password = password;
		this.orders= new LinkedHashMap<Integer, Order>();
		this.cart=new Cart();
	}

	public Customer() {
		super();
	}


	private int ID;
    private static int nbID;
    private String name;
    private String email;
    private String phoneNumber;
    private String account;
    private String password;
    private LinkedHashMap<Integer, Order> orders;
    private Cart cart;



	public String display() {
		// Chỉ hiển thị các thông tin an toàn
		StringBuilder sb = new StringBuilder();
		sb.append("ID: ").append(this.getID()).append("\n");
		sb.append("Name: ").append(this.getName()).append("\n");
		sb.append("Email: ").append(this.getEmail()).append("\n");
		sb.append("Phone Number: ").append(this.getPhoneNumber()).append("\n");
		// KHÔNG hiển thị account và password trực tiếp cho mục đích bảo mật
		// Có thể thêm dòng này để chỉ ra rằng chúng tồn tại nhưng bị ẩn
		sb.append("Account: [HIDDEN]").append("\n");
		sb.append("Password: [HIDDEN]").append("\n"); // Mật khẩu không bao giờ nên được hiển thị
		return sb.toString();
	}
	public void placeOrder(String address) {
    	Map<String, ArrayList<Product>> productsInCart=new LinkedHashMap<>();
    	for(Product product: cart.getItems()) {
    		if(!productsInCart.containsKey(product.getName())) {
    			productsInCart.put(product.getName(), new ArrayList<Product>());
    		}
    	productsInCart.get(product.getName()).add(product);
    	}
    	Order o=new Order(this,productsInCart,this.cart.totalCost(),address,"online");
    	OrderManagement.getOrders().put(o.getID(), o);
    	this.getCart().getItems().clear();
    	System.out.println("order ok");
    }

    //getter setter constructor
    public Customer(String name, String email, String phoneNumber) {
		super();
		this.nbID++;
		this.ID=this.nbID;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
	}
    
	public int getID() {
		return ID;
	}


	public void setID(int iD) {
		ID = iD;
	}


	public static int getNbID() {
		return nbID;
	}


	public static void setNbID(int nbID) {
		Customer.nbID = nbID;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}


	public Map<Integer, Order> getOrders() {
		return orders;
	}


	public void setOrders(Map<Integer, Order> orders) {
		this.orders = new LinkedHashMap<Integer, Order>(orders);
	}


	public Cart getCart() {
		return cart;
	}


	public void setCart(Cart cart) {
		this.cart = cart;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setOrders(LinkedHashMap<Integer, Order> orders) {
		this.orders = orders;
	}
    
 
    
}