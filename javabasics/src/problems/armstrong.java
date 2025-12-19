package problems;
import java.util.Scanner;
public class armstrong {
     static Scanner sc = new Scanner(System.in);
     public static void main(String[] args) {
		System.out.println("Enter your armstrong number");
		int number = sc.nextInt();
		
		int temp = number;
		int sum = 0,count = 0;
		
		//take the count
		while(number >0) {
			number /= 10;
			count++;
		}
		number = temp;
		
		while(number >0) {
			int prod = 1;
			int last = number%10;
			
			for(int i =0;i<count;i++) {
				
				prod *= last;
				}
			    
			    sum += prod;
			    number /=10;
		}
		if(temp == sum) 
			System.out.println("its an Armstrong number");
		else 
			System.out.println("its not an armstrong number");
		
	}
}
