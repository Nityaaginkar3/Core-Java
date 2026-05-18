package Inheritance;

public class Developer extends Employee {
	
	int age = 23;
	
	int empId= 110;
	
	
  
	
	@Override
	public void printCity() {
		super.printCity();
		System.out.println("Pune");
	}




	public void printProject() {
		System.out.println("Google");
	}

}
