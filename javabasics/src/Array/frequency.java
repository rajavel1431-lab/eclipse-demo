package Array;

class frequency {
    public static void freq(int[] a) {

        for (int i = 0; i < a.length; i++) {
            if (a[i] == Integer.MIN_VALUE)
                continue;

            int count = 1;

            for (int j = i + 1; j < a.length; j++) {  // ✅ use j < a.length
                if (a[i] == a[j]) {
                    count++;
                    a[j] = Integer.MIN_VALUE;  // ✅ mark duplicate
                }
            }

            System.out.println(a[i] + " " + count);
        }

    }

    public static void main(String[] args) {

        int[] a = {1, 0, 5, 0, 1, 2, 5, 1};
        freq(a);
    }
}
