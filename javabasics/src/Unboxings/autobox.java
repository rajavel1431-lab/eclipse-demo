package Unboxings;

public class autobox {
       public static void main(String[] args) {
		
    	   int a = 10;
    	   float b = 3.1f;
    	   double c = 2.1;
    	   long d = 987654321;
    	   char f = '$';
    	   boolean e = false;
    	   
    	   //Auto Unboxing Storing the data and Value
    	   
    	   Integer ref1 = a;
    	  Float ref2 = b;
    	   Double ref3 = c;
    	  Long ref4 = d;
    	  Character ref5 = f;
    	  Boolean ref6 = e;
    	   
    	   System.out.println(ref1);
    	   System.out.println(ref2);
    	   
    	   System.out.println(ref3);
    	   System.out.println(ref4);
    	   System.out.println(ref5);
    	   System.out.println(ref6);
	}
}
