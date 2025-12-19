package Finalizes;
import java.util.Objects;
public class Employee {
        
	int id;
	String name;
	
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	public String toString() {
		return id + ":" + name;
	}
	
	public boolean equals(Object obj) {
		if(obj instanceof Employee) {
			Employee e = (Employee)obj;
			
			return this.id == e.id && this.name.equals(e.name);
		}
		return false;
	}
		
		public int hashCode() {
			return Objects.hash(id,name);
		}
		
		public void finalize() {
			System.out.println("called before Garbage Collection");
		}
		
		public static void main(String[] args) {
			
			Employee e = new Employee(1,"dinga");
			Employee e1 = new Employee(2,"Danga");
			
			System.out.println(e);
			System.out.println(e1);
			
			e = null;
			e1 = null;
			
			
		System.gc();
			
		}
	
	
}
