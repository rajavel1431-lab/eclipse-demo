package oops;

 class student {
       String name;
       double mark;
       int age;
       
       student(String name,double mark,int age){
    	   this.name = name;
    	   this.mark = mark;
    	   this.age = age;
        }
       
       public void details() {
    	   System.out.println("name of the student:"+name);
    	   System.out.println("marks:"+mark);
    	   System.out.println("age:"+age);
       }
       
       
}
