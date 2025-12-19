package Interfaaces;

//interface class A {
//       void display();   
//}
//
//inteface class B extends A{
//	void print();
//}
//
//interface class C extends B{
//	public void print() {
//		System.out.println("printing");
//	}
//	
//	public void display() {
//		System.out.println("displaying");
//	}
//}

//Superclass
class A {
 public void display() {
     System.out.println("I am displaying");
 }
}

//Interface
interface B {
 void print();
}

//Subclass that extends A and implements B
class C extends A implements B {

 @Override
 public void print() {
     System.out.println("Printing");
 }
}



	