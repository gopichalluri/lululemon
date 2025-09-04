package presentation;

import dto.BookProduct;
import dto.ElectronicsProduct;
import model.Product;

public class ProductMain {

	public static void main(String[] args) {
		
		
		Product ele=new ElectronicsProduct("ele01", "laptop", 999, 36);
		
		Product book=new BookProduct("crime001", "godfather", 99, "hampitha");
		
		System.out.println(ele);
		System.out.println(book);

	}

}
