package oops;

public class Attributes1 {
      
	public static void main(String[] args) {
		
		Attributes obj = new Attributes();
		
		System.out.println(obj.name);
		System.out.println(obj.a);
		
		//obj.a = 12;  final keyword caanot be reassigned
		
		obj.name = "sanjay";
		
		System.out.println("after modifying"+obj.name);
		
		
	}
}
