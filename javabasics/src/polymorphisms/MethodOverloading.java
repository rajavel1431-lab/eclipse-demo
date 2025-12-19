package polymorphisms;

public class MethodOverloading {
        
	static int  Multiply(int x,int y) {
		 return x*y;
	}
	
	static double  Multiply(double x,double y) {
		 return x*y;
	}
	
	
	public static void main(String[] args) {
		System.out.println(MethodOverloading.Multiply(3,3));
		System.out.println(MethodOverloading.Multiply(3.3,3.5));
	}
}
