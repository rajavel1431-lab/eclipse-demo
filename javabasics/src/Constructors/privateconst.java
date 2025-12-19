package Constructors;

public class privateconst {
        
	private privateconst() {
		System.out.println("This is private constructor");
	}
	
	public static void displaytmsg() {
		System.out.println("hello i am public consturctor , so i am running");
	}
	
	public static void main(String[] args) {
		
		privateconst.displaytmsg();
	}
}
