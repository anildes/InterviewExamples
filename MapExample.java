package amrithatest;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class MapExample {
	
 public static void main(String[] args) {
	 
 Map<Integer, String> mymap = new TreeMap(Collections.reverseOrder());

 mymap.put(123, "Ram");
 mymap.put(456, "Lakshman");
 mymap.put(789, "Seeta");

 
 Iterator<Map.Entry<Integer, String>> myIterator=mymap.entrySet().iterator();
 

 while (myIterator.hasNext())
 {
	 Map.Entry<Integer, String> entry= myIterator.next();
	
	System.out.println("Key is "+entry.getKey());
	System.out.println("Value is "+entry.getValue());
	
 }
 
 


}

}
