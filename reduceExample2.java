package amrithatest;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;

/*The reduce method in Java Streams is used to aggregate or combine elements of a stream into a single result.
It's often used when you need to perform operations like summing,multiplying, finding maximum/minimum, or combining strings.
*/

/*
 the example we take would be take series of numbers multiply and give the product  
 */

public class reduceExample2 {
	
	
	public static void main(String[] args) {
		//Source of Stream
	   Stream<Integer> numbers = Stream.of(1,2,3,4,5);
	   //Functional interface defining the logic.
       BinaryOperator<Integer> summationAccumulationFunction = (Integer accumulator,Integer currentElement) -> accumulator + currentElement;
       //Passing the defined functional interface to reduce method 
       Optional<Integer> sum = numbers.reduce(summationAccumulationFunction);
       System.out.println("sum is " +sum);
	}


}
