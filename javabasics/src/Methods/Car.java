package Methods;

public class Car {
      public static void main(String[] args) {
		System.out.println("Hi i am main method");
		run();
		System.out.println("car stopped");
		System.out.println("bye from main method");
		return;//Optional
	}
      public static void run() {
    	  System.out.println("car is Running");
    	  changeGear(5);
    	  return;
      }
      
      public static void changeGear(int Gear) {
    	  System.out.println("car change the gear into"+Gear);
    	  System.out.println("car is Running Fast");
    	  
    	  return;
      }
}
