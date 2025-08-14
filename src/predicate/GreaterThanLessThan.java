package predicate;

import java.util.function.Predicate;

//write a predicate to check if the number is greater than or less than 10.
public class GreaterThanLessThan {

	public static void main(String[] args) {
		
		Predicate<Integer> p =  n -> n>10;
		System.out.println(p.test(100));
	}
}
