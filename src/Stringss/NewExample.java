package Stringss;

public class NewExample {

	public static void main(String[] args) {
		
		String s = "irise";
		String s1 = "irise";
       System.out.println(System.identityHashCode(s));
       System.out.println(System.identityHashCode(s1));
       s = s.toUpperCase();
       s1 = s1.toUpperCase();
       System.out.println(System.identityHashCode(s));
       System.out.println(System.identityHashCode(s1));
       System.out.println(s == s1);
       System.out.println(s.equals(s1));
	}
}
