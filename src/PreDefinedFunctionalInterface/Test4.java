package PreDefinedFunctionalInterface;

import java.util.function.Supplier;

public class Test4 {

	public static void main(String[] args) {
		Supplier<String> s = () -> {return "Nitya";};
		String t = s.get();
		System.out.println(t );
	}
}
