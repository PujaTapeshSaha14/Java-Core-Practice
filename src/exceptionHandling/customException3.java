package exceptionHandling;

public class customException3 {
	static void nameValidator(String name)throws NameNotPresentException{
		if(name==null || name.isEmpty()) {
			throw new NameNotPresentException("Name cannot be Empty");
		}
		else {
			System.out.println("Name is Valid");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			nameValidator("");
		}
		catch(NameNotPresentException e) {
			System.out.println(e.getMessage());
			
		}

	}

}
class NameNotPresentException extends Exception{
	public NameNotPresentException(String msg) {
		super();
	}
}