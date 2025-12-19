package polymorphisms;

import polymorphisms.parents.childclass;
import polymorphisms.parents.childclass1;

public class ParentMain {
   
	public static void main(String[] args) {
		
		parents p;
		 
		p = new childclass();
		p.print();
		
		p = new childclass1();
		p.print();
				
	}
}   
