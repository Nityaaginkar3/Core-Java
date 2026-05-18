package practice;

public class Student {
	
	int id;
	String name;
	long mobNo;
	String email;
	
	 static String college = "I-rise";
	 
	public Student(int id, String name, long mobNo, String email) {
		this.id=id;
		this.name=name;
		this.mobNo=mobNo;
		this.email=email;
		
	}
	
	public void Display() {
		System.out.println("Id = " +id);
		System.out.println("Name = " +name);
		System.out.println("MobNo = " +mobNo);
		System.out.println("Email = " +email);
		System.out.println("College = " +college);
		System.out.println("=========================");
		
	}	
	
	}
	 


