package oops;

public class personFactory {
        public static void main(String[] args) {
			
        	person p1 = new person();
        	person p2 = new person("Rajavel",30);
        	
        	p1.persondetails();
        	p2.persondetails();
        	
        	person p3 = new person("sanjay",22);
        	p3.persondetails();
		}
}
