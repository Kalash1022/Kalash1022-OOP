package product;

public class Toy extends Product {
    private String brand;
    private int suitableAge;

    @Override
    public String display() {
    	return this.getID()+"\n"+this.getName()+"\n"+this.getBrand()+"\n";
    }

    
    public Toy(String name, double purchasePrice, double sellPrice, String brand,int age) {
    	super(name,purchasePrice,sellPrice);
 		this.brand=brand;
 		this.suitableAge=age;
 	}
	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getSuitableAge() {
		return suitableAge;
	}

	public void setSuitableAge(int suitableAge) {
		this.suitableAge = suitableAge;
	}
}