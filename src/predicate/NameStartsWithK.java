package predicate;

import java.util.function.Predicate;

public class NameStartsWithK {

	public static void main(String[] args) {
		
		String [] nameList = {"Mallika", "Katrina", "Ravi", "Karuna", "Kashyap"};
		
//		Predicate to check name starts with K
		
		Predicate<String> isNameStartsWithK = name -> name.charAt(0)=='K';
		
		for(String x: nameList) {
			
			if(isNameStartsWithK.test(x)) {
				System.out.print(x+", ");
			}
		}
		
	}
}
