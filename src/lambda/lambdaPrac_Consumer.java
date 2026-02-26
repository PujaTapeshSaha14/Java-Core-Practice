package lambda;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Labour{
	String name;
	int salary;
	int experience;
	
	Labour(String name, int salary, int experience){
		this.name=name;
		this.salary=salary;
		this.experience=experience;
	}
}
public class lambdaPrac_Consumer {
	public static void main(String[] args) {
		
		
		ArrayList<Labour> emp1 = new ArrayList<>();
		emp1.add(new Labour("Rahul", 5000, 2));
		emp1.add(new Labour("Ayush", 9000, 1));
		emp1.add(new Labour("Puja", 8000, 2));
		emp1.add(new Labour("Raman", 2000, 1));
		
		Function<Labour, Integer>  f1 = emp-> (emp.salary*10)/100;
		
		Predicate<Integer> p1 = s-> s>500;
		
		Consumer<Labour> c1 = emp->{
			System.out.println(emp.name);
			System.out.println(emp.salary);
			System.out.println(emp.experience);
			
		};
		
		for (Labour w : emp1) {
			int bonus=f1.apply(w);
			if(p1.test(bonus)) {
				c1.accept(w);
			}
			
			
		}
				
	}

}
