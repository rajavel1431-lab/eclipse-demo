package Stringconcepts;

public class Test2 {
        
	public static void main(String[] args) {
		
		StringBuffer s1 = new StringBuffer("Java");
		
		StringBuilder s2 = new StringBuilder("Javascript");
		
		char[] a = {'A','B','C','D'};
		
		//covert Stringbuffer to String
		String ref1 = new String(s1);
		
		//Convert StringBuilder
		String ref2 = new String(s2);
		
		String ref3 = new String(a);
		
		System.out.println(ref1);
		System.out.println(ref2);
		System.out.println(ref3);
		
	}
}
