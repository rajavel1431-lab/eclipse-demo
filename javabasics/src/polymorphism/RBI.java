package polymorphism;

 class RBI {
    public RBI loanDetais() {
    	System.out.println("rate of interest is 6.5%");
    	return new RBI();
    }
}
 
 class SBI extends RBI{
	// @Override
	 
	 public SBI loanDetails() {
		 System.out.println("Rate of Interest 9%");
		 return new SBI();
	 }
 }

 class HDFC extends RBI{
	 public HDFC loanDetails() {
		 System.out.println("Rate of Interest 9%");
		 return new HDFC();
	 }
 }