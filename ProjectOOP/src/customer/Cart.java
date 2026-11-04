package customer;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import product.*;
import java.util.*;


public class Cart {

	
	private ArrayList<Product> items;
	private LinkedHashMap<String,ArrayList<Product>> items2=new LinkedHashMap<String,ArrayList<Product>>();


	public Cart(ArrayList<Product> items) {
		super();
		if(items!=null)
		this.items = new ArrayList<Product>(items);
		else this.items= new ArrayList<Product>();
	}
	public Cart() {
		super();
		this.items= new ArrayList<Product>();
	}



	//method------------------------
	public ObservableList<Product> filterById(String id){
		ObservableList<Product> filterList=  FXCollections.observableList(new ArrayList<Product>());
		if(!id.isEmpty())
		for(Product roduct:this.items) {
			if(Integer.toString(roduct.getID()).trim().toLowerCase().contains(id.trim().toLowerCase()))

				filterList.add(roduct);
		}
		else return this.getItemsOrdered();
		return filterList;
	}
	public ObservableList<Product> filterByTitle(String title){
		ObservableList<Product> filterList=  FXCollections.observableList(new ArrayList<Product>());
		if(!title.isEmpty())
		for(Product product:this.items) {
			if(product.getName().trim().toLowerCase().contains(title.trim().toLowerCase()))
				filterList.add(product);
		}
		else return this.getItemsOrdered();
		return filterList;
	}

	public int getQuantityItems(){
		return this.items.size();
	}

	public Product filterByID(int id) {
		for(Product i:this.items) {
			if(id==i.getID()) return i;
		}
		return null;
	}

	public void placeOrder() {
		this.items.clear();
		this.items2.clear();
	}
	public void addProduct(Product product) {
		if(items.contains(product)==false) {
			this.items.add(product);
			if(!this.items2.containsKey(product.getName()))
			this.items2.put(product.getName(),new ArrayList<Product>());


			this.items2.get(product.getName()).add(product);
		}

		else System.out.println("đã có trong giỏ");
	}
	public void removeProduct(Product product) {
		this.items.remove(product);
		this.items2.get(product.getName()).remove(product);
	}
	//totalCost
	public float totalCost() {
		float totalCost=0f;
		for(Product i:items)
			if(i!=null)
			totalCost+=i.getSellPrice();
		return totalCost;
	}

	//displayInfo
	public void displayInfo() {
		double totalCost=0D;
		System.out.println("Có tổng "+this.items.size()+" item trong giỏ");
		for(Product i:items) {
			if(i!=null) {
				totalCost+=i.getSellPrice();
				System.out.println(i.toString());
			}
		}
		System.out.println("Total Cost: " +String.format("%.2f" ,totalCost));
	}
	//search
	public void search(int dvdID) {
		for(Product i:items)
		if(i.getID()==dvdID) {
			System.out.println("tim kiem theo ID: "+ i.toString());
			return;
		}
			System.out.println("khong tim thay DVD");
	}
	public void search(String Title) {
		for(Product  i : items) {
			if(i.getName().equalsIgnoreCase(Title)){
				System.out.println("tim kiem theo Title: "+ i.toString());
				return;
			}

		}
		System.out.println("khong tim thay DVD");
	}
	public ArrayList<Product> getItems() {
		return items;
	}
	public void setItems(ArrayList<Product> items) {
		this.items = items;
	}
	public ObservableList<Product> getItemsOrdered() {
		if(this.items!=null) {
		ObservableList<Product> itemsOrdered= FXCollections.observableList(this.items);//FXCollections.observableArrayList
		return itemsOrdered;
		}
		else return FXCollections.observableArrayList();

	}
}


