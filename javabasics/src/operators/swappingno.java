package operators;

public class swappingno {
      public static void main(String[] args) {
    	  int a =5,b=10;
    	  
    	  System.out.println("Before swapping");
		System.out.println("a"+":"+a);
		System.out.println("b"+":"+b);
		
		//swapping using third variables
//		int temp = a;
//		a =b;
//		b = temp;
       
		
		//without using third variables
		a = a+b;
		b = a-b;
		a = a-b;
		
		System.out.println("After swapping");
		System.out.println("a"+":"+a);
		System.out.println("b"+":"+b);
		
	}
}
