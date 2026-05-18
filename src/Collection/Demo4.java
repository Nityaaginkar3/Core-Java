package Collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Demo4 {
	
	public static void main(String[] args) {
		
		List<Integer> l = new ArrayList<Integer>();
		
		l.add(12);
		l.add(15);
		l.add(12);
		l.add(null);
		System.out.println(l.toString());
		
		List<Integer> la = new LinkedList<Integer>();
		la.add(12);
		la.add(15);
		la.add(12);
		la.add(null);
		System.out.println(la.toString());
		
		Set<Integer> s = new HashSet<Integer>();
		s.add(123);
		s.add(-32444);
		s.add(322);
		s.add(264645);
		s.add(23);
		s.add(null);
		System.out.println(s.toString());
		
		
	//LinkedHashSet -> Insert Sequence Maintained
	Set<Integer> sa = new LinkedHashSet<Integer>();
	sa.add(123);
	sa.add(null);
	sa.add(-32432);
	sa.add(78976);
	sa.add(4364366);
	sa.add(123);
	System.out.println(sa.toString());
	
	
	Set<Integer> sb = new TreeSet<Integer>();
	sb.add(null);
	sb.add(134);
	sb.add(431);
	sb.add(33531);
	System.out.println(sb.toString());
	
	}

}
