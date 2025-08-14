package supplier;

import java.util.Date;
import java.util.function.Supplier;

public class Test {

	
	public static void main(String[] args) {
		
//		write a supplier to get system date
		
		Supplier<Date> getSystemDate= () -> new Date();
		System.out.println(getSystemDate.get());
		
		
//		write a supplier to fetch random value from array
		
		Supplier<String> fetchRandomName= () -> {
			
			String []names = {"Sunny", "Bunny", "Chinny", "Vinny"};
			int x= (int)Math.random()*4;
			return names[x];
		};
		
		System.out.println(fetchRandomName.get());
		System.out.println(fetchRandomName.get());
		System.out.println(fetchRandomName.get());
		System.out.println(fetchRandomName.get());
		
	}
}
