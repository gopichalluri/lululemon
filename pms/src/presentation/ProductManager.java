package presentation;

import dto.BookProduct;
import dto.ElectronicsProduct;
import model.Product;

public class ProductManager {
    // A fixed-size array to hold up to 5 products
    private Product[] products = new Product[5]; 
    private int productCount = 0;

    public void addProduct(Product product) {
        if (productCount < products.length) {
            products[productCount] = product; // This is polymorphism!
            productCount++;
        } else {
            System.out.println("Cannot add more products. The store is full.");
        }
    }

    public void showAllProductDetails() {
        System.out.println("\n--- All Products in the Catalog ---");
        for (int i = 0; i < productCount; i++) {
            // This is the core of polymorphism:
            // The program automatically calls the correct `displayProductDetails` method
            // based on the actual type of the object (ElectronicsProduct or BookProduct)
            products[i].displayProductDetails();
            System.out.println("-----------------------------------");
        }
    }

    public static void main(String[] args) {
        ProductManager manager = new ProductManager();

        // We can add different types of products to the same array
        manager.addProduct(new ElectronicsProduct("EL-001", "Smartphone", 799.99, 24));
        manager.addProduct(new BookProduct("BK-001", "Java for Beginners", 35.50, "Bjarne Stroustrup"));
        manager.addProduct(new ElectronicsProduct("EL-002", "Smartwatch", 249.99, 12));

        manager.showAllProductDetails();
    }
}