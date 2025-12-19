package MethodReferences;


//1. Reference to-a static method
interface Message {
	void display();
}

class Demo {
	public static void print() {
		System.out.println("Display same data");
	}
}

public class Main {
	public static void main(String[] args) {

		// ✅ Correct method reference syntax
		Message ref = Demo::print;

		// ✅ Calls Demo.print() method through interface reference
		ref.display();
	}
}
