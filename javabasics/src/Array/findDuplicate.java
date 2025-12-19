package Array;

import java.util.Arrays;

class findDuplicate {
   public static boolean solve(int[] a) {
	   Arrays.sort(a);
	   
	   for(int i =0;i<a.length-1;i++) {
		   if(a[i] == a[i+1]) {
			   
			   return false;
		   }
		   
	   }
	return true;
   }
   public static void main(String[] args) {
	
	   int [] a = {1,3,4,5,9,9};
	   System.out.println(Arrays.toString(a));
	   System.out.println(solve(a));
}
}
