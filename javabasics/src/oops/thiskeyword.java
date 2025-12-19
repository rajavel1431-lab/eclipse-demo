package oops;

class thiskeyword {
      int p =10;
      int q=20;
 
      thiskeyword(){
    	  this(14);
    	  System.out.println("html");
    	  
      }
      
      thiskeyword(int x){
    	  this(5.0,"hello");
    		  System.out.println("css");
    	  
      }
      
      thiskeyword(double x,String s){
    	  this(false);
    	  System.out.println("javascript");
      }
      
      thiskeyword(boolean x){
    	  //load instructor
    	  System.out.println("sql");
      }
      
      public static void main(String[] args) {
		
    	  thiskeyword a = new thiskeyword();
    	  System.out.println(a.p);
    	  System.out.println(a.q);
    	  
	}
      
}
