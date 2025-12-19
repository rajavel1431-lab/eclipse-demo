package Array;

import java.util.Arrays;

class duplicateTrue {
    public static boolean solve(int[] a) {
        Arrays.sort(a);

        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] == Integer.MIN_VALUE) {
                continue;
            }

            boolean dup_exist = false;

            if (a[i] == a[i + 1]) {
                dup_exist = true;
                a[i] = Integer.MIN_VALUE;

                if (dup_exist == false) {
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] a = {1,1, 2, 3, 4, 5, 6, 7};

        System.out.println(Arrays.toString(a));
        System.out.println(solve(a));
    }
}
