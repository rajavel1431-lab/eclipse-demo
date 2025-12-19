package controlflowstatement;
import  java.util.Scanner;
public class calculator {
	static Scanner sc = new Scanner(System.in);
        public static void main(String[] args) {
			System.out.println("Enter your first number");
			double res = sc.nextDouble();
			
			System.out.println("Enter your second number");
			double res1 = sc.nextDouble();
			
			System.out.println("Enter your characte +,-,*,%");
			char operator = sc.next().charAt(0);
			
			double output;
			
			switch(operator) {
			case '+':{
				output = res + res1;
				System.out.println("output is:"+output);
				break;
			}
			
			case '-':{
				output = res - res1;
				System.out.println("output is:"+output);
				break;
			}
			
			case '*':{
				output = res * res1;
				System.out.println("output is:"+output);
				break;
			}
			case'%':{
			if(res1!=0){
				output = res % res1;
				System.out.println("output is:"+output);
				break;
			}else {
				System.out.println("error division by zero");
			}
			break;
			}
			
			default:{
				System.out.println("Invalid operator");
			}
			
			}
			
			
		}
}
