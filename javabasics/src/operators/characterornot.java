package operators;
import java.util.Scanner;
public class characterornot {
	   static Scanner sc = new Scanner(System.in);
      public static void main(String[] args) {
		System.out.print("\t\t\tEnter the number or charc:");
		char data = sc.next().charAt(0);
		
		 String res = ( (data >= 'A' && data <= 'Z') || (data >= 'a' && data <= 'z') )
                 ? "Alphabet"
                 : ( (data >= '0' && data <= '9') ? "Number" : "Special Character" );
		 
		 System.out.println(res);
		
	}
}
