package Packages;

public class userdefin {
	    
	int a = 10;
			
	public void show() {
		System.out.println("I am bulit in package");
		 System.out.println(a);
		
	}
       
	public static void main(String[] args) {
		 
		 userdefin obj = new userdefin();
		 obj.show();
		
	}
}   
