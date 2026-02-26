package exceptionHandling;

public class customException1 {
	static void checkAge(int age) throws InvalidAgeException {
		if (age<18)
		{
			throw new InvalidAgeException("Age is not Valid");
		}
		else {
			System.out.println("Age is Valid");
		}
	}
	public static void main(String[] args) {
		try {
			checkAge(5);
		} catch (InvalidAgeException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
	}

}


class InvalidAgeException extends Exception{
	public InvalidAgeException(String msg) {
		super(msg);
	}
}