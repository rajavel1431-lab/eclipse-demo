package Native;

public class Employee implements Cloneable {
      
	int id;
	String name;
	double salary;
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
	public String toString() {
		return "Employee[id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	public static void main(String[] args) throws CloneNotSupportedException {
		  
		Employee e1 = new Employee(1, "Rajavel", 10000);
		Employee e2 = (Employee) e1.clone();
		
		System.out.println(e1);
		System.out.println(e2);
	}
}
