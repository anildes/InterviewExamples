package amrithatest;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

public class HashTableExample{
	
	public static void main(String args[])
	{
			
	Map mymap= new Hashtable();
	mymap.put("one","Rama");
	mymap.put("two","Seeta");
	mymap.put("three","Lakshamana");
	
	Iterator myIterator=mymap.entrySet().iterator();
	
	while (myIterator.hasNext())
		System.out.println("elements.."+myIterator.next());
	
	}
	
	

	
}
