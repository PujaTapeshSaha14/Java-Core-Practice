package Collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Product3 {

	String productName;
	String productCategory;
	int productPrice;
	
	public Product3(String productName, String productCategory, int productPrice) {
		
		this.productName= productName;
		this.productCategory = productCategory;
		this.productPrice = productPrice;
	}
	
	public static int productAvg(List<Product3> product, String categoryToSearch) {
	
		
		
	int count=0;
	int sum=0;
	
	for( Product3 p : product) {
	if(p.productCategory.equalsIgnoreCase(categoryToSearch)) {
			count=count+1;
			sum=sum+p.productPrice;
			
		}
	
	}
	if (count==0) {
		return 0;
	}
	else {
		return sum/count;
	}
}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Category to Search");
		String category= sc.nextLine();
		
		
		List<Product3> prodList= new ArrayList<>();
		prodList.add(new Product3("Canon", "Camera", 1200));
		prodList.add(new Product3("Sony", "Camera", 1500));
		prodList.add(new Product3("Jeans", "Clothes", 500));
		prodList.add(new Product3("Suit", "Clothes", 1500));
		prodList.add(new Product3("Top", "Clothes", 1000));
		prodList.add(new Product3("Samsung", "TV", 2500));
		prodList.add(new Product3("LG", "TV", 3400));
		prodList.add(new Product3("Table", "Furniture", 1560));
		prodList.add(new Product3("Chair", "Furniture", 1700));
		
		int avg= Product3.productAvg(prodList, category);
		
		
		if (avg==0) {
			System.out.println("-1");
		}
		else {
			System.out.println(avg);
		
		
		}
		
		
		
	}


}
