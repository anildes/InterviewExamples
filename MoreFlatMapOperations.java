package amrithatest;
import static java.util.function.Function.identity;
import static java.util.stream.Collectors.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class MoreFlatMapOperations {
	
	public static void main(String[] args) {
		
	Stream<String> words = Stream.of("Java", "Magazine", "is","the", "best");
	 
	 Map<Character,Long> letters=words.flatMap(word -> word.chars().mapToObj(c -> (char) c)).collect(Collectors.groupingBy(c -> c,Collectors.counting())); 
	 letters.forEach((letter, count) -> System.out.println(letter + " occurs " + count + " time(s)"));
	 
}
}
