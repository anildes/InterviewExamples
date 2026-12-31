package amrithatest;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlattenArraywithFlatmap {
	
	public static void main(String args[]) {
	String[][] dataArray = new String[][] { { "a", "b" }, { "c", "d" }, { "e", "f" }, { "g", "h" } };
	String[] flatArray = Stream.of(dataArray).flatMap(Stream::of).toArray(String[]::new);
	System.out.println(Arrays.toString(flatArray));			

	}
}