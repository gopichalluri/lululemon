package model;
public class Product {
    protected final String productId; // 'protected' allows child classes to access this
    protected String name;
    protected double price;

    public Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public String getProductId() { return this.productId; }
    public String getName() { return this.name; }
    public double getPrice() { return this.price; }
    
    // A method to be overridden by child classes
    public void displayProductDetails() {
        System.out.println("Product ID: " + this.productId);
        System.out.println("Name: " + this.name);
        System.out.println("Price: $" + this.price);
    }
}