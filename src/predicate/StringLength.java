package predicate;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;

//write a predicate to check String length greater than 5

public class StringLength {

	public static void main(String[] args) {
		
		Predicate<String> p= s -> s.length()>5;
		System.out.println(p.test("Ravi"));
		System.out.println(p.test("abcdef"));
		
//		write a predicate to check if ccollection is empty
		Predicate<Collection> p1 = c -> c.isEmpty();
		ArrayList l = new ArrayList();
		l.add("Ravi");
		ArrayList l1 = new ArrayList();
		System.out.println(l.isEmpty());
		System.out.println(l1.isEmpty());
	}
}
