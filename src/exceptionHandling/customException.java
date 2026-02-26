package exceptionHandling;

public class customException {
	static void balanceCheck(int bal) throws LowBalanceException{
		if(bal<500) {
			throw new LowBalanceException("Balance is less than 500");
		}
		else {
			System.out.println("Balance is ok");
		}
	}
	public static void main(String args[])
	{
		try {
			balanceCheck(200);
		}
		catch(LowBalanceException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
class LowBalanceException extends Exception{
	public LowBalanceException(String msg) {
		super(msg);
	}
}