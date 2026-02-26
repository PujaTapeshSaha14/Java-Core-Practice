package Collection;

import java.util.Stack;

//LIFO
public class learnStack {
	public static void main(String args[]) {
	Stack<String> animal = new Stack<>();
	animal.push("Cat");
	animal.push("Dog");
	animal.push("Lion");
	animal.push("Deer");
	
	System.out.println(animal);
	
	System.out.println(animal.peek());
	animal.pop();
	System.out.println(animal);
	}
}
