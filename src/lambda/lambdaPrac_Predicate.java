package lambda;

import java.util.ArrayList;
import java.util.function.Predicate;
class Employee{
		String name;
		int salary;
		int experience;
		
		Employee(String name, int salary, int experience){
			this.name=name;
			this.salary=salary;
			this.experience=experience;
		}
	}

	class lambdaPrac_Predicate{
	public static void main(String[] args) {
		Predicate<String> p1= n->n.length()>4;
		Predicate<Integer> p2= s->s>4000;
		Predicate<Integer> p3= e->e>=2;
		
		
		ArrayList<Employee> emp = new ArrayList<>();
		emp.add(new Employee("Rahul", 5000, 2));
		emp.add(new Employee("Ayush", 9000, 1));
		emp.add(new Employee("Puja", 8000, 2));
		emp.add(new Employee("Raman", 2000, 1));
		
		for(Employee e : emp) {
			System.out.println(p1.test(e.name));
			System.out.println(p2.test(e.salary));
			System.out.println(p3.test(e.experience));
		}
		
	}
	
}
