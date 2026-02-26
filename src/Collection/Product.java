package Collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Product {
	String productName;
	String productCategory;
	int productPrice;
	
	public Product(String productName, String productCategory, int productPrice) {
		
		this.productName= productName;
		this.productCategory = productCategory;
		this.productPrice = productPrice;
	}
	
	public static Product productSearch(List<Product> product, String categoryToSearch) {
	
		
		
	Product cheapest = null;
	
	for( Product p : product) {
	if(p.productCategory.equalsIgnoreCase(categoryToSearch)) {
		if(cheapest==null || p.productPrice<cheapest.productPrice) {
			cheapest=p;
		}
	}
	}
	return cheapest;
}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Category to Search");
		String category= sc.nextLine();
		
		List<Product> prodList= new ArrayList<>();
		prodList.add(new Product("Canon", "Camera", 1200));
		prodList.add(new Product("Sony", "Camera", 1500));
		prodList.add(new Product("Jeans", "Clothes", 500));
		prodList.add(new Product("Top", "Clothes", 1000));
		prodList.add(new Product("Samsung", "TV", 2500));
		prodList.add(new Product("LG", "TV", 3400));
		prodList.add(new Product("Table", "Furniture", 1560));
		prodList.add(new Product("Chair", "Furniture", 1700));
		
		
		Product cheapestProd= Product.productSearch(prodList, category);
		if (cheapestProd==null) {
			System.out.println("-1");
		}
		else {
		System.out.println(cheapestProd.productPrice);
		
		}
		
		
	}
}

