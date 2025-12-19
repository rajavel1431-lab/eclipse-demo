package Methods;

public class returnType {
     public static void main(String[] args) {
    	 
		System.out.println("hi i  am main method");
		int res = solve(true);
		System.out.println("result is:"+res);
		System.out.println("Bye from main method");
	}
     
     public static int solve(boolean a) {
    	 if(a) 
    		 System.out.println("Java");
    	 else 
    		 System.out.println("python");
    		 return 10;
    		 
    	 
       }
     
}
