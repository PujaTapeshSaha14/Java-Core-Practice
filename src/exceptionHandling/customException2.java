package exceptionHandling;

public class customException2 {
	static void checkGender(String gen) throws InvalidGenderException{
		if (gen.equalsIgnoreCase("Male") || gen.equalsIgnoreCase("Female")) {
			System.out.println("Gender is Valid");
		}
		else {
			
			throw new InvalidGenderException("Invalid Gender");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			checkGender("lFemae");
			
		}
		catch(InvalidGenderException e) {
			System.out.println(e.getMessage());
		}
	}

}

class InvalidGenderException extends Exception{
	public InvalidGenderException(String msg) {
		super(msg);
	}
}