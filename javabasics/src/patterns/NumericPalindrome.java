package patterns;

public class NumericPalindrome {
    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {
            // print spaces
            for (int space = 1; space <= n - i; space++) {
                System.out.print(" ");
            }

            // print increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            // print decreasing numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }

            // move to next line
            System.out.println();
        }
    }
}
