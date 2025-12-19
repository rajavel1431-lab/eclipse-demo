package Static;

class staticMethods {

    // Corrected method
    public static int calculateInteger() {
        int R = 3 * 2;   // declare R
        int P = 0;       // declare P
        @SuppressWarnings("unused")
		int I = 0;       // declare I
        P = I = R;       // assign R to I and P
        return P;        // return P
    }

    public static void main(String[] args) {
        int result = calculateInteger();
        System.out.println("Result: " + result);
    }
}
