package String;
import java.util.*;
class anagrams {
	  static Scanner sc  = new Scanner(System.in);
      public static boolean isAnagram(String str1,String str2) {
    	  
    	  str1 = str1.toLowerCase();
    	  str2 = str2.toLowerCase();
    	  
    	  char[] ch1 = str1.toCharArray();
    	  char[] ch2 = str2.toCharArray();
    	  
    	  Arrays.sort(ch1);
    	  Arrays.sort(ch2);
    	  
    	  str1 = new String(str1);
    	  str2 = new String(str2);
    	  
    	  if(str1.equals(str2)) {
    		  return true;
    	  }else {
    		  return false;
    	  }
    	    	  
      }
      
      public static void main(String[] args) {
		
    	  System.out.print("Enter your first String");
    	    String str1 = sc.nextLine();
    	  
    	  System.out.print("Enter your second String");
    	    String str2 = sc.nextLine();
    	  
    	  if(isAnagram(str1,str2)) {
    		  System.out.println("its an panagram");
    	  }else {
    		  System.out.println("its not an panagram");
    	  }
    	  
	}
}
