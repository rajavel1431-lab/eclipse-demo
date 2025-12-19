package String;
import java.util.Scanner;
class countThenumChar {
	 static Scanner sc = new Scanner(System.in);
    public static String pattern(String str) {
    	
    	str = str+" ";
    	char cur = str.charAt(0);
    	String num = "";
    	String res = "";
    	
    	for(int i = 1;i<str.length();i++) {   // start from 1, since cur = str.charAt(0)
    		char ch = str.charAt(i);
    		
    		if(Character.isDigit(ch)) {
    			num += ch;   // fixed assignment
    		}
    		else {
    			for(int j = 1;j<=Integer.parseInt(num);j++) {
    				res+= cur;
    			}
    			cur = ch;   // move this outside loop
    			num = "";
    		}
    	}
    	return res;  // fixed return position
    }
    public static void main(String[] args) {
		System.out.println("Enter your String");
		String str = sc.nextLine();
		System.out.println(pattern(str));
	}
}
