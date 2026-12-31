package amrithatest;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class MapExampleWithStream {
	
	public static void main(String[] args) {
		 
		 Map<Integer, String> mymap = new TreeMap();

		 mymap.put(123, "Ram");
		 mymap.put(456, "Lakshman");
		 mymap.put(789, "Seeta");
         //mymap.forEach((k,v)->System.out.println("Key is "+k+" Value is "+v));
         mymap.entrySet().stream().forEach((e)->System.out.println("Key is "+e.getKey()+" Value is "+e.getValue()));
         
         

}
}
