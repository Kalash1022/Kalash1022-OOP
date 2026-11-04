package product;

public class Stationary extends Product {
    private String brand;
    private String category;
    
    public Stationary(String name, double purchasePrice, double sellPrice, String brand, String category) {
    	super(name,purchasePrice,sellPrice);
 		this.brand=brand;
 		this.category=category;
 	}
    @Override
    public String display() {
    	return this.getID()+"\n"+this.getName()+"\n"+this.getBrand()+"\n";
    }
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
}
