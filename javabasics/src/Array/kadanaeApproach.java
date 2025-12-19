package Array;

class kadanaeApproach {
    public static int max1(int[] a) {
        int sum = 0, Maximum = Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            
            Maximum = Math.max(sum, Maximum);
            
            sum = (sum<0) ? 0:sum;
        }

        return Maximum;
    }

    public static void main(String[] args) {
        int[] a = {1, -2, 3, 4, -1, 2};

        int res = max1(a);
        System.out.println(res);
    }
}
