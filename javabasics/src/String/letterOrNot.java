package String;

public class letterOrNot {
       
	public static void main(String[] args) {
		
		String s = "H-E-L-L-O";
		for(int i = 0;i<s.length();i++) {
			System.out.println(Character.isLetter(s.charAt(i)));
		}
	
	}
	
}
