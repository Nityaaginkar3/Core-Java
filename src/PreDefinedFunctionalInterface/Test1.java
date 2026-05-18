package PreDefinedFunctionalInterface;

import java.util.function.Predicate;

//Predicate Functional Interface
public class Test1 {

	public static void main(String[] args) {
		Predicate<Integer> p = x ->x % 2 == 0;
		  Boolean result = p.test(26);
		  System.out.println(result);
	
		  
		  //Starts with
		  Predicate<String> pb = y -> y.startsWith("A");
		  System.out.println(pb.test("April"));
	
		  //Ends with
		  Predicate<String> pd = m -> m.endsWith("y");
		  System.out.println(pd.test("Monday"));
	}
}
