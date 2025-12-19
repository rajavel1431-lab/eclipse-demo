package Methods;

public class privates {
      // Private method → accessible only inside this class
      private void display1() {
    	  System.out.println("hi I am private access modifier");
      }
      
      // Public method acts as a "bridge" to access the private method
      public void calldisplay1() {
    	  display1();   // ✅ allowed (same class)
      }
}
 
class privates2 {
      public static void main(String[] args) {
		
    	  privates obj = new privates();
    	  
    	  // obj.display1(); // ❌ Not allowed (private method can't be accessed outside its class)
    	  obj.calldisplay1(); // ✅ Works because it's public
      }
}
