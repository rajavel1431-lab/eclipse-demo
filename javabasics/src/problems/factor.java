package problems;
import java.util.Scanner;
public class factor {
	static Scanner sc = new Scanner(System.in);
      public static void main(String[] args) {
		 System.out.println("Enter your number");
		 int n = sc.nextInt();
		 
		 System.out.println("factor of n:"+n+" sre");
		 for(int i = 1;i<=n;i++) 
			if(n%i==0) {
				 System.out.print(i+" ");
			}
			 
		 
		
	}
}
