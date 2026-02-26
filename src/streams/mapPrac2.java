package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;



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
public class mapPrac2 {

	public static void main(String[] args) {
		
		ArrayList<Worker> empList = new ArrayList<>();
		empList.add(new Worker("Rahul", 5000, 2));
		empList.add(new Worker("Ayush", 9000, 1));
		empList.add(new Worker("Puja", 8000, 2));
		empList.add(new Worker("Raman", 2000, 1));
		
		List<String> result=empList.stream().filter(e-> e.salary>5000).map(e-> e.name).collect(Collectors.toList());
		System.out.println(result);
		
		
		
	}

}
