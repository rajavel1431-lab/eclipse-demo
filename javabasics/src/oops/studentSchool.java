package oops;

public class studentSchool {
       public static void main(String[] args) {
		
    	   student student1 = new student("raja",99,12);
    	   student student2 = new student("rajadurai",33,13);
    	   student student3 = new student("san",9,14);
    	   student student4 = new student("sara",1,15);
    	   
    	   student[] students = {student1,student2,student3,student4};
    	   
    	   for(int i = 0;i<students.length;i++) {
    		   if(students[i].mark<35) {
    			   students[i].details();
    			   System.out.println("this student is failed students");
    			   System.out.println("**************");
    		   }
    	   }
    	   
	}
       
}
