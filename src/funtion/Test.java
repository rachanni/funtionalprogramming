package funtion;

import java.util.function.Function;


public class Test {

	
	public static void main(String[] args) {
		
		//write a function to return length of the string
		Function<String, Integer> lengthOfTheString = s -> s.length();
		System.out.println(lengthOfTheString.apply("Durga"));
		
//		write a funtion to return square of the number
		Function<Integer, Integer> squareOfNumber= n -> n*n;
		System.out.println(squareOfNumber.apply(5));
		
//		write a function to remove space present in the string
		Function<String, String> removeSpaceInString = s -> s.replaceAll(" ", "");
		String s = "Durga  Software      Solution Hyderabad";
		System.out.println(removeSpaceInString.apply(s));
		
	}
}
