package lambda;

import java.util.ArrayList;
import java.util.function.Function;

class Worker{
	String name;
	int salary;
	int experience;
	
	Worker(String name, int salary, int experience){
		this.name=name;
		this.salary=salary;
		this.experience=experience;
	}
}
public class lambdaPrac_Function {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Function<String, Integer> f1 = n-> n.length();
		Function<Integer, Integer> f2 = s-> s+1000;
		
		
		ArrayList<Worker> emp1 = new ArrayList<>();
		emp1.add(new Worker("Rahul", 5000, 2));
		emp1.add(new Worker("Ayush", 9000, 1));
		emp1.add(new Worker("Puja", 8000, 2));
		emp1.add(new Worker("Raman", 2000, 1));
		
		for(Worker e : emp1) {
			System.out.println(f1.apply(e.name));
			System.out.println(f2.apply(e.salary));
			
			
		}
		

	}

}
