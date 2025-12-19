package Methodsbasics;

public class method {
        public void Print() {
        	System.out.println("this is an method call");
        }
        
        public static void main(String[] args) {
			
        	method obj = new method();
        	
        	
        	//pre-defined method     = user defined method	
        	obj.Print();
        	System.out.println(obj.hashCode());//calling pre-defined methods
		}
}
