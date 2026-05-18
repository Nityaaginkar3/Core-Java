package Stringss;

public class DemoThree {
	
	public static void main(String[] args) {
		// Strings are immutable in java 
		String s = "irise";
		System.out.println(System.identityHashCode(s));
		s = s.toUpperCase();
		System.out.println(System.identityHashCode(s));
		s = s.toLowerCase();
		System.out.println(System.identityHashCode(s));
		
		System.out.println(s);
	}

}
