package Array;

import java.util.Arrays;

class shift01 {
    public static int[] shift(int[] a) {
        int l = 0, r = a.length - 1;

        while (l < r) {
            if (a[l] == 1 && a[r] == 0) {
                // swap
                int temp = a[l];
                a[l] = a[r];
                a[r] = temp;
                l++;
                r--;
            } else {
                if (a[l] == 0) l++; // left is fine, move right
                if (a[r] == 1) r--; // right is fine, move left
            }
        }
        return a;
    }

    public static void main(String[] args) {
        int[] a = {1, 0, 1, 0, 1, 0, 0, 0, 1, 1, 1};
        System.out.println(Arrays.toString(a));
        int[] res = shift(a);
        System.out.println(Arrays.toString(res));
    }
}
