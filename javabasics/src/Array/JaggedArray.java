package Array;

public class JaggedArray {
       public static void main(String[] args) {
		
    	   int [][] a = {
    			   {10,20,30},
    			   {50,60,70},
    			   {90,100,110}
    	   };
    	   
    	   for(int i = 0;i<a.length;i++) {
    		   for(int j = 0;j<a[i].length;j++) {
    			   System.out.print(a[j][i]+" ");
    		   }
    		   System.out.println();
    	   }
    	
	}
}
