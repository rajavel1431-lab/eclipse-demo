package String;

public class charcDigitorNot {
       
	public static void main(String[] args) {
		
		String s = "6H72JK";
		for(int i = 0;i<s.length();i++) {
			System.out.println(Character.isDigit(s.charAt(i)));
		}
	
	}
	
}
