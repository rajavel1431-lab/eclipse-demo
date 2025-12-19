package oops;

 class supercall {
      String name;
      int age;
      
      supercall(String name,int age){
    	  this.name = name;
    	  this.age = age;
      }
 }
      class stud extends supercall{
    	  String  standard;
    	  
    	  stud(String name,int age,String standard){
    		  super(name,age);
    		  this.standard = standard;
    	  }   	    	  
      
      
      public void detailsofstudent() {
    	  System.out.println("name:"+name);
    	  System.out.println("age:"+age);
  		System.out.println("standard"+standard);
  		System.out.println("************");
      }
      }
     
      
      
    	  
	

