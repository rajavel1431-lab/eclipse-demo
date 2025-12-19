package String;

public class strTochar {
       
	public static void main(String[] args) {
		
		String str = "Love";
		
		char[] ch = str.toCharArray();
		
		for(int i  = 0;i<ch.length;i++) {
			System.out.println(ch[i]);
		}
	}
}
