package String;
import java.util.*;
 class panagrams {
	 static Scanner sc = new Scanner(System.in);
      public static  boolean isPanagram(String str) {
    	  str = str.toLowerCase();
    	  boolean[] occuring = new boolean[26];
    	  for(int i = 0;i<str.length();i++) {
    		  char ch = str.charAt(i);
    		  
    		  if(ch>='a' && ch<='z') {
    			  
    			  occuring[ch - 'a'] = true;
    		  }
       	  }
    	  
    	  for(int i = 0;i<occuring.length;i++) {
    		  if(!occuring[i]){
      		  return false;
    		  }
    	  }
    	  return true;
      }
      
      public static void main(String[] args) {
		
    	  System.out.print("Enter your String");
    	  String str = sc.nextLine();
    	  
    	  System.out.println(isPanagram(str)?"its an panagram": "not an panagram");
    	  
	}
}
