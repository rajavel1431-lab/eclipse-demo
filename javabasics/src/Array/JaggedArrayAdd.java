package Array;

public class JaggedArrayAdd {
       public static void main(String[] args) {
		
    	   int [][] a = {
    			   {10,20,30},
    			   {50,60,70},
    			   {90,100,110}
    	   };
    	   int [][] b  = {
    			   {1,2,4},
    			   {5,6,7},
    			   {8,9,10}
    	   };
    	   for(int i = 0;i<a.length;i++) {
    		   for(int j = 0;j<a[i].length;j++) {
    			   System.out.print(a[i][j]+b[i][j]+" ");
    		   }
    		   System.out.println();
    	   }
    	
	}
}
