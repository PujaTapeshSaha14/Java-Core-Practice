package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Student1{
	String name;
	int studentId;
	int grade;
	
	Student1(String name, int studentId, int grade){
		this.name=name;
		this.studentId=studentId;
		this.grade=grade;
	}
}
public class parallelStream {

	public static void main(String[] args) {
		List<Student1> l1 = new ArrayList<Student1>();
		l1.add(new Student1("Puja", 101, 2));
		l1.add(new Student1("Ayush", 102, 3));
		l1.add(new Student1("Rohan", 103, 1));

	
		l1.stream().filter(x-> x.name.length()>4).forEach(y-> System.out.println(y.name+" "+y.studentId+" "+y.grade));
		
		l1.parallelStream().filter(x-> x.name.length()>4).forEach(y-> System.out.println(y.name+" "+y.studentId+" "+y.grade));
		
		l1.stream().parallel().filter(x-> x.name.length()>4).forEach(y-> System.out.println(y.name+" "+y.studentId+" "+y.grade));
	}

}
