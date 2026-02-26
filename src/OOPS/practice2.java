package OOPS;

public class practice2 {
	interface Vehicle {
	    void start();
	    void stop();
	}

	 class Car implements Vehicle {
	    public void start() {
	        System.out.println("Car starting...");
	    }

	    public void stop() {
	        System.out.println("Car stopping...");
	    }
	}


}
