package amrithatest;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashTableExample{
	
	public static void main(String args[])
	{
			
	Map mymap= new LinkedHashMap();
	mymap.put("one","Rama");
	mymap.put("two","Seeta");
	mymap.put("three","Lakshamana");
	mymap.put("fourth","Hanumana");
	
	Iterator myIterator=mymap.entrySet().iterator();
	
	while (myIterator.hasNext())
		System.out.println("elements.."+myIterator.next());
	    myIterator.remove();
	    System.out.println("elements.."+myIterator.next());
	
	}
	
	

	
}
