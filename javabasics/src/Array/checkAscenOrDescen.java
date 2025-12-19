package Array;

import java.util.Arrays;

class checkAscenOrDescen {
    public static boolean check(int[] a) {
    	
    	//Assumption
    	boolean isAscending = true;
    	boolean isDescending = true;
    	
    	//Ascending check
    	for(int i = 0; i < a.length-1; i++) {
    		if(a[i] > a[i+1]) {   // ✅ fixed (was a[i-1])
    			isAscending = false;
    			break;
    		}
    	}
    		
    	//Descending check
    	for(int i1 = 0; i1 < a.length-1; i1++) {
    		if(a[i1] < a[i1+1]) {  // ✅ fixed (was >)
    			isDescending = false;
    			break;
    		}
    	}
    	
    	// ✅ moved out of loop
    	if(isAscending) {
    		System.out.println("sorted in ascending");
    	}
    	else if(isDescending) {
    		System.out.println("sorted in descending");
    	}
    	else {
    		System.out.println("not sorted");
    	}
    	
    	return isAscending || isDescending;  // ✅ must return boolean
    }

    public static void main(String[] args) {
    	int [] a = {50,40,30,20,10};
    	Arrays.sort(a);
    	System.out.println(Arrays.toString(a));
    	
    	System.out.print(check(a));
    }
}
