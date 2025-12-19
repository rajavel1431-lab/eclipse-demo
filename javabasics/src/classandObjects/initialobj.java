package classandObjects;

public class initialobj {
      
	//Initializing object using method
	
	static String name;
	static int age;
	
	static void set(String n, int a) {
		name = n;
		age = a;
	}
	
	static void get() {
		System.out.println("name"+name);
		System.out.println("age"+age);
	}
}
