package consumer;

import java.util.function.Consumer;

public class Test {

	public static void main(String[] args) {
		
//		write a consumer to print input on e screen
		
		Consumer<String> printOnScreen= s -> System.out.println(s);
		
		printOnScreen.accept("Hello, world!");
		printOnScreen.accept("Durga Software Solution");
	}
}
