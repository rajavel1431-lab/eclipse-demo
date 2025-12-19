package Abstractions;

interface  KYC {
         void identify();
}

interface loan{
	    void eligibility();
}

class Bank implements KYC,loan{
	public void identify() {
		System.out.println("checking pan and ashaar");
	}
	
	public void eligibility(){
		System.out.println("check loan eligibility");
	}
}
