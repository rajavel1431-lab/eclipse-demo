package controlflowstatement;
import java.util.Scanner;
public class elseif {
	
		static Scanner sc = new Scanner(System.in);
	     public static void main(String[] args) {
			System.out.println("Enter a number");
			int num = sc.nextInt();
			
			if(num == 0) {
				System.out.println("It s an zero");
			}
			 
			else if(num >0) {
					System.out.println("Its an positive");
			}
				
			    
			else{
				System.out.println("I am negative");
			}
			
		}
}
