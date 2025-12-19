package Array;

class sumOfsubArrayMax {
    public static int max1(int[] a) {
        int Maximum = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            int sum = 0;
            for (int j = i; j < a.length; j++) {  // start from i
                sum += a[j]; 
                Maximum = Math.max(sum, Maximum);
            }
        }

        return Maximum;
    }

    public static void main(String[] args) {
        int[] a = {1, -2, 3, 4, -1, 2};

        int res = max1(a);
        System.out.println(res);
    }
}
