package predicate;

import java.util.function.Predicate;

public class PredicateDefaultMethod {

	public static void main(String[] args) {
		
		int []arr= {0, 5, 10, 1, 89, 70, 25};
		
//		Predicate to check if the number is greater than 10
		Predicate<Integer> isGreaterThanTen = n -> n>10;
		
//		Predicate to check even number
		Predicate<Integer> isEven = n -> n%2 ==0;
		
		System.out.println("The number greater than 10 are: ");
		m1(isGreaterThanTen,arr);
		
		System.out.println("The even number are: ");
		m1(isEven, arr);
		
		
		
//		do we need to write a new predicate to check number not greater than 10?
//		no ! b/c we have already written a predicate to check 
//		and we will use negate() deafult method 
		
		System.out.println("The number not greater than 10 are: ");
		m1(isGreaterThanTen.negate(), arr);
		
//		the number greater than 10 and even 
		System.out.println("The number greater than 10 and even are: ");
		m1(isGreaterThanTen.and(isEven), arr);
		
//		the number greater than 10 or even
		System.out.println("The number greater than 10 or even are: ");
		m1(isEven.or(isGreaterThanTen), arr);
		
		
		
		
		
	}
	
	public static void m1(Predicate<Integer> p, int [] arr) {
		
		for(int x: arr) {
			
			if(p.test(x)) {
				System.out.print(x +",");
			}
		}
		System.out.println();
	}
}
