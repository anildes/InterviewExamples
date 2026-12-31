package amrithatest;

import java.util.Arrays;
import java.util.List;

/*The reduce method in Java Streams is used to aggregate or combine elements of a stream into a single result.
It's often used when you need to perform operations like summing,multiplying, finding maximum/minimum, or combining strings.
*/

/*
 the example we take would be take series of numbers multiply and give the product  
 */

public class reduceExample {
	
	
	public static void main(String[] args)
	{
		 List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
		 System.out.println(numbers.stream().reduce(1,(a,b)->a*b));
	}

}
