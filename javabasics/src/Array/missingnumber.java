package Array;

import java.util.Arrays;

public class missingnumber {
    public static void missing(int[] a) {
        for (int i = 0, j = 1; j <= a[a.length - 1]; j++) { // loop until max element
            if (i < a.length && a[i] == j) {
                i++; // number exists in array → move pointer
            } else {
                System.out.println("Missing: " + j); // number not in array
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 4, 6, 7, 9};
        missing(a);
        System.out.println(Arrays.toString(a));
    }
}
