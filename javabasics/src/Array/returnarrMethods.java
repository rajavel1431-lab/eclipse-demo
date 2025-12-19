package Array;

public class returnarrMethods {
    public static void main(String[] args) {
        int arr[] = m1();   // call the method that returns array

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
    }

    // ✅ method returning integer array
    public static int[] m1() {
        return new int[] {1, 2, 3};
    }
}
