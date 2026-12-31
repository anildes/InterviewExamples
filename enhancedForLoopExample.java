package amrithatest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class enhancedForLoopExample {

	public static void main(String[] args) {

		String names1[] = { "Alice", "Tom", "Bob", "Brandon", "John", "James", "Ben" };

		List<String> names = new ArrayList<>(Arrays.asList(names1));
		List<String> bNames = new ArrayList<>();
		for (String name : names) {
			if (name.startsWith("B")) {
				bNames.add(name);
			}
		}
		
	   names.removeAll(bNames);
	   names.forEach(System.out::println);

	}
}
