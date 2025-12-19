package polymorphism;

public class Variableshadowing {
    @SuppressWarnings("static-access")
	public static void main(String[] args, char[] m) {

        System.out.println(m);       // (1)
        System.out.println(A.m);     // (2)

        A ref1 = new B1();
        System.out.println(ref1.m);  // (3)
        System.out.println(ref1.n);  // (4)

        B1 ref2 = new B1();
        System.out.println(ref2.m);  // (5)
        System.out.println(ref2.n);  // (6)
    }
}
