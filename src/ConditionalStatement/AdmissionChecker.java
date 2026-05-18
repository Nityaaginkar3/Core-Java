package ConditionalStatement;

public class AdmissionChecker {
public static void main(String[] args) {
	int maths = 51;
	int science = 49;
	int english = 51;
	int age = 19;
	
	int totalMarks = maths + science + english;
	
	if(age>17) {
		if(maths>50 && science > 50 && english > 50) {
			if(totalMarks >=160) {
			System.out.println("Eligible for admission");
			
		}else {
			System.out.println("Not eligible due to total marks <= 160");
			
		
	 }
	}
	else {
		System.out.println("Not eligile bcoz one of the subject has marks less than 50");
	 
	}
} 
else {
	System.out.println("Not eligible for admission for age less than 17");
}
}
}
