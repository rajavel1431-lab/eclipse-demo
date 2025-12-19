package oops;

 class B {
     int x;
}
 
 class A extends B{
	 int y;
	 
	 public static void main(String[] args) {
		
		 A a = new A();
		 
		 //supercall its default in the code
		System.out.println(a.x);
		System.out.println(a.y);
	}
 }
