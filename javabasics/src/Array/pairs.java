package Array;

class pairs {
     public static void pairs1(int[] a) {
    	 
    	 for(int i = 0;i<a.length-1;i++) {
    		 for(int j = i+1;j<a.length;j++) {
    			 System.out.print(a[i]+","+a[j]+"\t");
    		 }
    		 System.out.println();
       	 }
    	
     }
     public static void main(String[] args) {
		 
    	 int [] a = {8,3,4,5,2};
    	 pairs1(a);
    	 
	}
}
