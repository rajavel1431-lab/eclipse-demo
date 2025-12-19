package oops;

 class person {
      String name;
      int age;
      
      static String language = "Tamil";
      
      public person() {
    	  name = "raja";
    	  age = 13;
      }
      
      public  person(String n,int a) {
    	  name = n;
    	  age  = a;
      }
      
      public void persondetails() {
    	  System.out.println("personName:"+name);
    	  System.out.println("age of the persom"+age);
    	  System.out.println("language:"+language);
      }
      
      
}
