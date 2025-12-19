package patterns;

public class fulldiamondwithsapce {

    public static void main(String[] args) {
        int n = 5;

        // Upper part
        for (int i = 1; i <= n; i++) {
            // print leading spaces
            for (int space = 1; space <= n - i; space++) {
                System.out.print(" ");
            }
            // print stars and spaces (hollow logic)
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (j == 1 || j == (2 * i - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Lower part
        for (int i = n - 1; i >= 1; i--) {
            // print leading spaces
            for (int space = 1; space <= n - i; space++) {
                System.out.print(" ");
            }
            // print stars and spaces (hollow logic)
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (j == 1 || j == (2 * i - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
