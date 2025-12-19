package String;
import java.util.Scanner;

class palindromeOrNot {
    
    public static String reverse(String s) {
        String rev = "";  // initialize outside the loop
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            rev = ch + rev;  // prepend character
        }
        return rev;
    }
    
    public static boolean isPalindrome(String s) {
        String rev = reverse(s);
        System.out.println("Reversed String: " + rev);
        
        return s.equalsIgnoreCase(rev); // compare with reverse
    }
    
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("Enter your String:");
        String str = sc.nextLine();
        
        if (isPalindrome(str)) {
            System.out.println("It is a palindrome");
        } else {
            System.out.println("It is not a palindrome");
        }
    }
}
