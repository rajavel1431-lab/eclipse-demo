package problems;
import java.util.Scanner;
public class happyNumber {
     static Scanner sc = new Scanner(System.in);
     public static void main(String[] args) {
		System.out.println("Enter yout number");
		int number = sc.nextInt();
		
		int result = number;
		
		while(result != 1 && result!=4) {
			result = sumofSquares(result);
		}
		if(result == 1) {
			System.out.println("its a happy number");
		}else {
			System.out.println("its not an happy number");
		}
	}
     static int sumofSquares(int num) {
    	 int sum = 0;
    	 while(num > 0) {
    		 int digit = num%10;
    		 sum += digit*digit;
    		 num/=10;
    	 }
    	 return sum;
     }
}
