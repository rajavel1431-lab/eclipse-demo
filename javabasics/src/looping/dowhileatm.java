package looping;
import java.util.Scanner;
public class dowhileatm {
	static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
		
    	int correctedpin = 1234;
    	int enteredpin;
    	int attempts = 0;
    	int maxattempts = 3;
    	
    	do {
    		System.out.println("Enter your pin");
    		enteredpin = sc.nextInt();
    		attempts++;
    	
    		if(enteredpin != correctedpin) {
    			System.out.println("try again");
    		}
    		
    		if(enteredpin == correctedpin) {
    			System.out.println("correct pin grant access");
    		}
    		
    		else {
    			System.out.println("your card has been blocked");
    		}
    	}while(attempts < maxattempts);
    }
}
    	
    	
	

