package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Student{
	String name;
	int studentId;
	int grade;
	
	Student(String name, int studentId, int grade){
		this.name=name;
		this.studentId=studentId;
		this.grade=grade;
	}
}
public class flatmapPrac2 {

	public static void main(String[] args) {
	List<Student> l1 = new ArrayList<Student>();
			l1.add(new Student("Puja", 101, 2));
			l1.add(new Student("Ayush", 102, 3));
			l1.add(new Student("Rohan", 103, 1));
			
	List<Student> l2 = new ArrayList<Student>();
			l2.add(new Student("Kiran", 106, 4));
			l2.add(new Student("Roshni", 107, 5));
			l2.add(new Student("Abhay", 108, 6));	
			
	List<List<Student>> studenList = Arrays.asList(l1, l2);
	
	for(List<Student> l : studenList) {
		for(Student s : l) {
			System.out.println(s.name);
		}
	}
	
	List<String> nameList=studenList.stream().flatMap(sList-> sList.stream().map(s-> s.name)).collect(Collectors.toList());
	
	System.out.println(nameList);
	
	studenList.stream().flatMap(sList->sList.stream().filter(s-> s.name.length()>4 && s.grade>2)).forEach(x-> System.out.println(x.name));
	
	List<Student>result = studenList.stream().flatMap(sList-> sList.stream()).collect(Collectors.toList());
	for(Student s : result) {
		System.out.println(s.name);
	}
	
	}

}
