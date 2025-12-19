package constructorOverloadings;

public class Const {
       
	Const(String name){
		System.out.println("Constructor with one - argument String "+name);
	}
	
	Const(String name, int age){
		System.out.println("Constructor with double - argument String "+name+" ,"+"age="+age);
	}
	
	Const(long no){
		System.out.println("Constructor with one - argument String "+no);
	}
}
