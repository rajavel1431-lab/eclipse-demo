package AnnonymousClass;

interface Qsipders{
	void tech();
}

interface Jspiders{
	void tech();
}
 class Trainer {
     
	 public static void main(String[] args) {
		
		 Qsipders qsp = new Qsipders(){
			  
			 public void tech() {
				 System.out.println("Tech Testing");
				 
			 }
		 };
		 qsp.tech();
		 
		
		 Jspiders jsp = new Jspiders() {
			 public void tech() {
				 System.out.println("Tech java");
			 }
		 };
		 
		 jsp.tech();
	}
}
