package String;
import java.util.*;

class countOfrcharacter {
    static Scanner sc = new Scanner(System.in);

    public static String solve(String str) {
        String res = "";
        int count = 1;

        for (int i = 1; i < str.length(); i++) {  
            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                res = res + str.charAt(i - 1) + count;
                count = 1;
            }
        }

        // Add the last character and its count
        res = res + str.charAt(str.length() - 1) + count;

        return res;
    }

    public static void main(String[] args) {
        System.out.println("Enter your String");
        String str = sc.nextLine();
        System.out.println(solve(str));
    }
}
