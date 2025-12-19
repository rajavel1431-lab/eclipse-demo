package Array;

import java.util.Arrays;

class reverseArray {
  public static void solve(int[] a) {
	 
	  int l =0;int r = a.length-1;
	  while(l<r) {
		  int temp = a[l];
		  a[l] = a[r];
		  a[r] = temp;
		  l++;
		  r--;
	  }
  }
	  public static void main(String[]args) {
	  int [] a = {10,20,30,40,50};
	  System.out.println("before swapping"+Arrays.toString(a));
	  solve(a);
	  System.out.println("After swapping"+Arrays.toString(a));
 
  }
	  
}
