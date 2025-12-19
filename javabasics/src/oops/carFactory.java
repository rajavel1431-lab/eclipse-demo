package oops;

public class carFactory {
     public static void main(String[] args) {
		
    	 car car1 = new car();
    	 car car2 = new car();
    	 
    	 System.out.println(car1.brand);
    	 System.out.println(car1.model);
    	 
    	 car1.start();
    	 car2.stop();
    	 car2.cardetails();
	}
}
