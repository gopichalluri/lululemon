package dto;

import model.Product;

public class ElectronicsProduct extends Product {
    private int warrantyPeriodInMonths;

    public ElectronicsProduct(String productId, String name, double price, int warrantyPeriodInMonths) {
        // 'super()' calls the constructor of the parent 'Product' class
        super(productId, name, price); 
        this.warrantyPeriodInMonths = warrantyPeriodInMonths;
    }

    public int getWarrantyPeriodInMonths() {
        return this.warrantyPeriodInMonths;
    }

    // This method overrides the parent's method to add specific details
    @Override
    public void displayProductDetails() {
        super.displayProductDetails(); // Calls the parent's method first
        System.out.println("Warranty: " + this.warrantyPeriodInMonths + " months");
    }

	@Override
	public String toString() {
		return "ElectronicsProduct [warrantyPeriodInMonths=" + warrantyPeriodInMonths + ", productId=" + productId
				+ ", name=" + name + ", price=" + price + ", getWarrantyPeriodInMonths()=" + getWarrantyPeriodInMonths()
				+ ", getProductId()=" + getProductId() + ", getName()=" + getName() + ", getPrice()=" + getPrice()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}
}