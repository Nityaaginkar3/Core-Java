package StreamApi;

import java.util.Arrays;
import java.util.List;

public class Test1 {
	
	public static void main(String[] args) {
		 
		List<Integer> l = Arrays.asList(132,143,314,4,21,134,41,113,31,43);
		
		l.stream()
		.filter(x -> x %3 == 0)
		.filter(x -> x %2 == 0)
		.map(y -> y * 10)
		.forEach(x -> System.err.println(x));
		
		Long v = l.stream()
		.filter(x -> x %3 == 0)
		.filter(x -> x %2 == 0)
		.map(y -> y * 10)
		.count();
		System.out.println("Count is : " +v);
				
	}

}
