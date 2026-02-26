package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
public class filterPrac2 {
	
	public static void main(String[] args) {
		ArrayList<Employee> empList = new ArrayList<>();
		empList.add(new Employee("Rahul", 5000, 2));
		empList.add(new Employee("Ayush", 9000, 1));
		empList.add(new Employee("Puja", 8000, 2));
		empList.add(new Employee("Raman", 2000, 1));
		
		List<Employee> result = empList.stream().filter(s -> s.salary>5000 ).collect(Collectors.toList());
		empList.stream().filter(s -> s.salary>5000 ).forEach(pr-> System.out.println(pr.name));
		for ( Employee e : result) {
		System.out.println(e.name);
		
	}

}
}