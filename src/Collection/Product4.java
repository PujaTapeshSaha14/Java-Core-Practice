package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Product4 {

	String productName;
	String productCategory;
	int productPrice;
	
	public Product4(String productName, String productCategory, int productPrice) {
		
		this.productName= productName;
		this.productCategory = productCategory;
		this.productPrice = productPrice;
	}
	
	public static List<Product4> productInEachCategory(List<Product4> product, String categoryToSearch) {
	
		List<Product4> prodInEachCategory= new ArrayList<>();
		
	
	for( Product4 p : product) {
	if(p.productCategory.equalsIgnoreCase(categoryToSearch)) {
		prodInEachCategory.add(p);
		}
	
	}
	
	return prodInEachCategory;
}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Category to Search");
		String category= sc.nextLine();
		
		
		List<Product4> prodList= new ArrayList<>();
		prodList.add(new Product4("Canon", "Camera", 1200));
		prodList.add(new Product4("Sony", "Camera", 1500));
		prodList.add(new Product4("Jeans", "Clothes", 500));
		prodList.add(new Product4("Suit", "Clothes", 1500));
		prodList.add(new Product4("Top", "Clothes", 1000));
		prodList.add(new Product4("Samsung", "TV", 2500));
		prodList.add(new Product4("LG", "TV", 3400));
		prodList.add(new Product4("Table", "Furniture", 1560));
		prodList.add(new Product4("Chair", "Furniture", 1700));
		
		List<Product4> result= Product4.productInEachCategory(prodList, category);
		
		
		if (result.isEmpty()) {
			System.out.println("-1");
		}
		else {
			result.sort(Comparator.comparingInt(p -> p.productPrice));
			for(Product4 e : result )
			System.out.println(e.productName+" "+e.productCategory+" "+e.productPrice);
		
		
		}
		
		
		
	}

}
