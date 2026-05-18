package Array;

import java.util.Scanner;

public class demo3 {

	public static void main(String[] args) {
		
		Student s1 = new Student();
		s1.setId(101);
		s1.setName("David");
	    s1.setCity("Delhi");
	    
	    Student s2 = new Student();
		s2.setId(102);
		s2.setName("Ram");
	    s2.setCity("Mumbai");
 
	    Student s3 = new Student();
	    s3.setId(103);
	    s3.setName("Shubham");
	    s3.setCity("Banglore");
	    
	    Student s4 = new Student();
		s4.setId(104);
		s4.setName("Michael");
	    s4.setCity("Pune");
	    
	    Student[] studentArray = {s1,s2,s3,s4};
	  //  Scanner sc = new Scanner(System.in);
	  //  System.out.println("Enter City: ");
	  //  String city = sc.next();
	    
	    for(int i = 0; i < studentArray.length; i++) {
	    //	System.out.println(studentArray[i].getId());
	    //	System.out.println(studentArray[i].getName());
	    //	System.out.println(studentArray[i].getCity());
	    	
	    	if(studentArray[i].getCity().equals("Pune")) {
	    		System.out.println(studentArray[i].getId());
	    	    System.out.println(studentArray[i].getName());
	    	   	System.out.println(studentArray[i].getCity());
	    	}
	    }
	}
	    
}
