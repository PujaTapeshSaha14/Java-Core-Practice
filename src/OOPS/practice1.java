package OOPS;

public class practice1 {
	

	 void print(String s, int i) {
	        System.out.println("String, int");
	    }

	    void print(int i, String s) {
	        System.out.println("int, String");
	    }

	    public static void main(String[] args) {
	    	practice1 obj = new practice1();
	        obj.print("Java", 10);   // Output: String, int
	        obj.print(10, "Java");   // Output: int, String
	    }

}
