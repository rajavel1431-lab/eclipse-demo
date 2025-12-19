package polymorphism;


//Methodsn Shadowing
class A1 {
    public static void dance() {
        System.out.println("hip hop");
    }
}

class B2 extends A1 {
    public static void dance() {
        System.out.println("Bharathanattiyam");
    }

    public static void main(String[] args) {
    	dance();
        @SuppressWarnings("unused")
		A1 ref1 = new B2();
        A1.dance();   // (1)
        
        @SuppressWarnings("unused")
		B2 ref2 = new B2();
        B2.dance();   // (2)
    }
}
