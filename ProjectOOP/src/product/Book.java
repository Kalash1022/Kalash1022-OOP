package product;

import java.time.LocalDate;

public class Book extends Product {
    private String author;
    private LocalDate publishDate;
    private String category;

    @Override
    public String display() {
    	return this.getID()+"\n"+this.getName()+"\n"+this.getAuthor()+"\n";
    }
    // setter + constructor
    public Book(String name, double purchasePrice, double sellPrice,String author, LocalDate date, String category) {
    	super(name,purchasePrice,sellPrice);
    	this.author=author;
    	this.publishDate=date;
    	this.category=category;
 	}
	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public LocalDate getPublishDate() {
		return publishDate;
	}

	public void setPublishDate(LocalDate publishDate) {
		this.publishDate = publishDate;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}
}