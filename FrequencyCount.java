package amrithatest;


import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.TreeMap;


public class FrequencyCount
{
public static void main(String[] args) {
	{
		List<Integer> mynumbers = Arrays.asList(4, 4, 6, 4);
		//loop thru the list using for loop 
		//Put the element as the key and frequency as value in a map
		//check if the key is already present in the map add 1 to the value if it is present
		//if not present then add the key with value 1
		
		//Declare the map
		/*
		 * Map<Integer,Integer> mymap= new HashMap<>();
		 * 
		 * for (int i=0; i<mynumbers.size();i++) { //extract the key which is a number
		 * Integer num = mynumbers.get(i); if(mymap.containsKey(num)) {
		 * mymap.put(mynumbers.get(i), mymap.get(mynumbers.get(i))+1); } else {
		 * mymap.put(mynumbers.get(i), 1); }
		 * 
		 * } System.out.println("Frequency count of numbers is " + mymap);
		 */
		
		TreeMap<Object, Long> mymap= new TreeMap<>();
		
		 mymap = mynumbers.stream().collect(Collectors.groupingBy(i -> i, TreeMap::new,Collectors.counting()));
		 
		 System.out.println("Frequency count of numbers is " + mymap);
				
		
		/*
		 * mynumbers.stream().collect(Collectors.groupingBy(i -> i)).forEach((key,
		 * value) -> System.out.println("Number: " + key + ", Frequency: " + value));
		 */
		
	
}
}
}