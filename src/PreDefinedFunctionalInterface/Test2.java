package PreDefinedFunctionalInterface;

import java.util.function.Function;

public class Test2 {

	public static void main(String[] args) {
		
		Function<Integer, Integer> square = x -> x*x;
		Integer a = square.apply(5);
		System.out.println(a);
		
		//Count number of alphabets in string
		
		Function<String, Integer> CountAlphabets = str -> str.length();
		int value = CountAlphabets.apply("Monday");
		System.out.println(value);
		
		//*****
		
		
	}
}
