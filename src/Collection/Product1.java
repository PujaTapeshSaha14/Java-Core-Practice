package Collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Product1 {

	String productName;
	String productCategory;
	int productPrice;
	
	public Product1(String productName, String productCategory, int productPrice) {
		
		this.productName= productName;
		this.productCategory = productCategory;
		this.productPrice = productPrice;
	}
	
	public static int productCount(List<Product1> product, String categoryToSearch) {
	
		
		
	int count=0;
	
	for( Product1 p : product) {
	if(p.productCategory.equalsIgnoreCase(categoryToSearch)) {
			count=count+1;
		}
	
	}
	return count;
}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Category to Search");
		String category= sc.nextLine();
		
		List<Product1> prodList= new ArrayList<>();
		prodList.add(new Product1("Canon", "Camera", 1200));
		prodList.add(new Product1("Sony", "Camera", 1500));
		prodList.add(new Product1("Jeans", "Clothes", 500));
		prodList.add(new Product1("Suit", "Clothes", 1500));
		prodList.add(new Product1("Top", "Clothes", 1000));
		prodList.add(new Product1("Samsung", "TV", 2500));
		prodList.add(new Product1("LG", "TV", 3400));
		prodList.add(new Product1("Table", "Furniture", 1560));
		prodList.add(new Product1("Chair", "Furniture", 1700));
		
		int c=Product1.productCount(prodList, category);
		
		if (c==0) {
			System.out.println("-1");
		}
		else {
		System.out.println(c);
		
		}
		
		
		
	}
}
