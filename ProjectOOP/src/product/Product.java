package product;

import javafx.scene.image.Image;

public abstract class Product {
 

	protected int ID;
    protected String name;
    protected double purchasePrice;
    protected double sellPrice;
    protected static int nbID;
    protected Image shape;

	public double calProfit() {
		return sellPrice - purchasePrice;
	}
    public String display() { return "";}
    // getter, setter, constructor

    public Product(String name, double purchasePrice, double sellPrice) {
    	this.nbID++;
 		this.ID=this.nbID;
 		this.name = name;
 		this.purchasePrice = purchasePrice;
 		this.sellPrice = sellPrice;
 		
 	}
    
	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPurchasePrice() {
		return purchasePrice;
	}
	public void setPurchasePrice(double purchasePrice) {
		this.purchasePrice = purchasePrice;
	}
	public double getSellPrice() {
		return sellPrice;
	}
	public void setSellPrice(double sellPrice) {
		this.sellPrice = sellPrice;
	}
	public static int getNbID() {
		return nbID;
	}
	public static void setNbID(int nbID) {
		Product.nbID = nbID;
	}
	public Image getShape() {
		if(this.shape!=null)
		return shape;
		
		else {
			this.shape=new Image(getClass().getResourceAsStream("/product_image/not_found_image.jpg"));
			return this.shape;
		}
	}
	public void setShape(Image shape) {
		this.shape = shape;
	}
}