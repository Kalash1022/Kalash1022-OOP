package order;

import customer.*;
import java.util.*;
import product.*;
import java.time.LocalDate;

public class Order {
    
	public Order() {
		super();
	}
	private int ID;
    private static int nbID;
    private Customer customer;
    private Map<String, ArrayList<Product>> items;
    private double totalAmount;
    private String address;
    private String typeOfOrder;
    private LocalDate orderDate;

	public double calTotal() {
		double sum = 0;
		if (items != null) {
			for (ArrayList<Product> productList : items.values()) {
				for (Product p : productList) {
					sum += p.calProfit();
				}
			}
		}
		return sum;
	}
    public String display() {
    	String info="";
    	info= "Order information=======================\n"+this.ID+"\n" +
    	"Total price: "+ this.totalAmount+"\n"+
    			"Address: "+this.address+"\n"+
    	"Order date: "+this.orderDate+"\n" 
    			+"Customer information======================= \n"+ this.getCustomer().display()
    			+"\n Item in order =======================\n";
    	for(String key:this.items.keySet())
    		info=info+ key+"     X"+this.items.get(key).size()+"\n";
    	return info;
    	}
    public void displayItemQty(String name, int n) { }
    
    public Order(Customer customer, Map<String, ArrayList<Product>> items, double totalAmount, String address,String typeOfOrder) {
		super();
		this.nbID++;
		this.ID=this.nbID;
		this.customer = customer;
		this.items = new LinkedHashMap<String, ArrayList<Product>>(items);
		
		this.address= address;
		this.totalAmount = totalAmount;
		this.typeOfOrder = typeOfOrder;
		this.orderDate = LocalDate.now();
	}
    public Order(Customer customer,  ArrayList<Product> items, double totalAmount, String address,String typeOfOrder) {
  		super();
  		this.nbID++;
  		this.ID=this.nbID;
  		this.customer = customer;
  		this.items = new LinkedHashMap<String, ArrayList<Product>>();
  		for(Product p: items) {
  			if(!this.items.containsKey(p.getName())) {
  				this.items.put(p.getName(), new ArrayList<Product>());
  			}
  			this.items.get(p.getName()).add(p);

  		}
  		this.address= address;
  		if(totalAmount>0)
  		this.totalAmount = totalAmount;
  		else{
  				this.totalAmount=this.calTotal();
  			}
  		this.typeOfOrder = typeOfOrder;
  		this.orderDate = LocalDate.now();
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
		Order.nbID = nbID;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Map<String, ArrayList<Product>> getItems() {
		return items;
	}
	public void setItems(Map<String, ArrayList<Product>> items) {
		this.items = items;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getTypeOfOrder() {
		return typeOfOrder;
	}
	public void setTypeOfOrder(String typeOfOrder) {
		this.typeOfOrder = typeOfOrder;
	}
	public LocalDate getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
}