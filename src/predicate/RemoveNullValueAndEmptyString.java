package predicate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Predicate;

public class RemoveNullValueAndEmptyString {

	public static void main(String[] args) {
		
		String []names = {"Durga", " ", null, "Ravi", "", "Shiva", null};
		
		System.out.print("Original string: ");
		for(String x:names) {
			System.out.print(x +" ");
		}
		
		System.out.println();
		
//		Predicate to remove null value and empty string
//		Predicate<String> isNullOrEmpty= s -> s.equals(null) || s.equals("");
		
		Predicate<String> isNullOrEmpty= s -> s != null && s.length()!=0;
		
		
		
//		ArrayList<String> al= new ArrayList<>(Arrays.asList(names));
		
//		Iterator itr = al.iterator();
//		while(itr.hasNext()) {
//			
//			String element = (String)itr.next();
//			if(isNullOrEmpty.test(element)) {
//				al.remove(element);
//			}
//		}
		
//		String [] back =al.toArray(new String[0]);
//		for(String x: back) {
//			System.out.println("After removing null and empty string: "+x);
//		}
		
		ArrayList<String> al= new ArrayList<>();
		
//		only add those element which are not null or not empty
		for(String x: names) {
			
			if(isNullOrEmpty.test(x)) {
				al.add(x);
			}
		}
		
		System.out.println("The list of valid string: "+al);
	}
}
