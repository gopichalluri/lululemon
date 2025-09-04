package dto;

import model.Product;

public class BookProduct extends Product {
    private String author;

    public BookProduct(String productId, String name, double price, String author) {
        // Calls the parent's constructor
        super(productId, name, price);
        this.author = author;
    }

    public String getAuthor() {
        return this.author;
    }

    // Overrides the parent's method to add book-specific details
    @Override
    public void displayProductDetails() {
        super.displayProductDetails(); // Calls the parent's method
        System.out.println("Author: " + this.author);
    }

	@Override
	public String toString() {
		return "BookProduct [author=" + author + ", productId=" + productId + ", name=" + name + ", price=" + price
				+ ", getAuthor()=" + getAuthor() + ", getProductId()=" + getProductId() + ", getName()=" + getName()
				+ ", getPrice()=" + getPrice() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}
    
}