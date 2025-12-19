package looping;
import java.util.Scanner;
public class dowhile {
	static Scanner sc = new Scanner(System.in);
      public static void main(String[] args) {
    	  
    	  System.out.println("1.SayHello");
    	  System.out.println("2.Saybye");
    	  System.out.println("3.Saygdn");
		System.out.println("Enter a choice");
		int input = sc.nextInt();
		
		switch(input) {
		case 1: {
			System.out.println("hello");
			break;
		}
		
		case 2: {
			System.out.println("bye");
			break;
		}
		
		case 3: {
			System.out.println("gdn");
			break;
		}
		
		
		default: {
			System.out.println("Invalid date");
		}
		}while(input != 3);
	}
}
