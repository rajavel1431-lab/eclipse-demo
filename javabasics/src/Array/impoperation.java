package Array;

import java.util.Arrays;

public class impoperation {
     public static void main(String[] args) {
		
    	 int [] a = new int [5];
    	 
    	 System.out.println(a.length);
    	 //a[2] = 3.14 its an error heterogeneous element not allowed
    	 a[3] = 1;
    	 a[4] = 5;
    	 
    	 System.out.println(a[3]);
    	 System.out.println(a[4]);
    	 //System.out.println(a[19]);  arrayindexoutofbounce error
    	 
    	 
    	 char [] b = new char[5];
    	 b[0] = 'a';
    	 b[1] = 'b';
    	 
    	 
    	 System.out.println(Arrays.toString(a));
    	 System.out.println(Arrays.toString(b));
	}
}
