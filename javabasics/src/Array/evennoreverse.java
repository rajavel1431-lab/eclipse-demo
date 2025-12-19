package Array;

public class evennoreverse {
    public static void main(String[] args) {

        int[][] a = {
            {8, 2, 3, 4, 6},
            {2, 1, 5, 3},
            {1, 3, 4, 2, 6, 8},
            {6, 4, 3}
        };

        for (int i = 0; i < a.length; i++) {
            if (i % 2 == 0) { // even row -> reverse order
                for (int j = a[i].length - 1; j >= 0; j--) {
                    System.out.print(a[i][j] + " ");
                }
            } else { // odd row -> normal order
                for (int j = 0; j < a[i].length; j++) {
                    System.out.print(a[i][j] + " ");
                }
            }
            System.out.println(); // move to next row
        }
    }
}
