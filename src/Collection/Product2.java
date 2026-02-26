package Collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Product2 {

	String productName;
	String productCategory;
	int productPrice;
	
	public Product2(String productName, String productCategory, int productPrice) {
		
		this.productName= productName;
		this.productCategory = productCategory;
		this.productPrice = productPrice;
	}
	
	public static List<Product2> productUnderLimitList(List<Product2> product, String categoryToSearch, int pricelm) {
	
		
		List<Product2> prodUnderLimit= new ArrayList<>();

	
	for( Product2 p : product) {
	if(p.productCategory.equalsIgnoreCase(categoryToSearch)) {
			if(p.productPrice<=pricelm) {
				prodUnderLimit.add(p);
			}
		}
	
	}
	return prodUnderLimit;
}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Category to Search");
		String category= sc.nextLine();
		
		Scanner sc1 = new Scanner(System.in);
		System.out.println("Enter Price Limit");
		int priceLimit= sc1.nextInt();
		
		List<Product2> prodList= new ArrayList<>();
		prodList.add(new Product2("Canon", "Camera", 1200));
		prodList.add(new Product2("Sony", "Camera", 1500));
		prodList.add(new Product2("Jeans", "Clothes", 500));
		prodList.add(new Product2("Suit", "Clothes", 1500));
		prodList.add(new Product2("Top", "Clothes", 1000));
		prodList.add(new Product2("Samsung", "TV", 2500));
		prodList.add(new Product2("LG", "TV", 3400));
		prodList.add(new Product2("Table", "Furniture", 1560));
		prodList.add(new Product2("Chair", "Furniture", 1700));
		
		List<Product2> result=Product2.productUnderLimitList(prodList, category, priceLimit);
		
		
		if (result.isEmpty()) {
			System.out.println("-1");
		}
		else {
		for ( Product2 e: result) {
			System.out.println(e.productName+" "+ e.productCategory+" "+ e.productPrice);
		}
		
		}
		
		
		
	}

}
