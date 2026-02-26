package Collection;

import java.util.ArrayList;
import java.util.List;

public class userDefinedObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<User> users = new ArrayList<>();
		users.add(new User("Tara", 22));
		users.add(new User("Siva", 31));
		users.add(new User("Pooja", 25));
		users.add(new User("Ram Kumar", 27));

		users.forEach(user -> {
			System.out.print("Name : " + user.getName() + "\nAge :" + user.getAge() + "\n");
		});

	}
}

class User {
	private String name;
	private int age;

	public User(String n, int a) {
		name = n;
		age = a;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public void setName(String n) {
		name = n;

	}

	public void setAge(int a) {
		age = a;
	}
}
