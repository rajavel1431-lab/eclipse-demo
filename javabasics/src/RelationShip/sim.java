package RelationShip;

class sim {
      String company;
      String type;
      double price;
      
      public sim(String company,String type,double price) {
    	  this.company = company;
    	  this.type = type;
    	  this.price = price;
      }
    //getters
	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getType() {
		return type;
	}
    
	
	//setters
	public void setType(String type) {
		this.type = type;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	public void detailsofsim() {
		System.out.println("company name:"+company);
		System.out.println("type of sim:"+type);
		System.out.println("price of sim:"+price);
	}
}
