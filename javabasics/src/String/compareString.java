package String;
import java.util.Scanner;
public class compareString {
	static Scanner sc  = new Scanner(System.in);
     public static void main(String[] args) {
		
    	 System.out.println("Enter your wifename1:");
    	 String wife1 = sc.nextLine();
    	 
    	 System.out.println("Enter your wifename2:");
    	 String wife2 = sc.nextLine();
    	 
    	 if(wife1.equals(wife2)) {
    		 System.out.println("one wife");
    	 }else {
    		 System.out.println("mulitiple wifes");
    	 }
    	 
    	 
	}
}
