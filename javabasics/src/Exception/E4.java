package Exception;

public class E4 {
       public static void main(String[] args) {
		
    	   System.out.println("planned Started");
    	   try {
    		   System.out.println(4/0); 
    	   }catch(NullPointerException e) {
    		   e.printStackTrace();
    		   System.out.println("Mars");
    	   }
    	   
    	   System.out.println("planned End");
    }
}
