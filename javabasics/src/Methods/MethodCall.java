package Methods;

public class MethodCall {
      public static void main(String[] args) {
		System.out.println("Hi i am main method");
		sheela(23);
		System.out.println("bye from main method");
		return;//Optional
	}
      public static void sheela(int age) {
    	  System.out.println("hi i am sheela");
    	  System.out.println("my age is:"+age);
    	  System.out.println("bye from sheela");
    	  return;
      }
}
