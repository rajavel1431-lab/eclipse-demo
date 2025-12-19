package Array;
import java.util.*;
public class sumofarray {
   static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
		System.out.print("Enter yout array size");
		int size = sc.nextInt();
		
		int [] a = new int[size];
		
		int res = solve(a);
		System.out.println(Arrays.toString(a));
		System.out.println("total sum of result is"+res);
	
	}
    public static int solve(int[] x) {
    	int sum = 0;
    	for(int i =0;i<x.length;i++) {
    	System.out.println("array of each ellement+a["+i+"]");
    	x[i] = sc.nextInt();
    	sum += x[i];
    	}
    	return sum;
    }
}
