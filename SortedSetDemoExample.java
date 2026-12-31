package amrithatest;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetDemoExample{
	
	
	public static void main (String args[])
	{
		SortedSet myset= new TreeSet();
		myset.add("Bat");
		myset.add("StumpsNeartheBatsman");
		myset.add("WicketKeeperGloves");
		myset.add("BatsMenGloves");
		myset.add("Helmets");
		myset.add("Helmets");
		myset.add("Guards");
		myset.add("CricketBag");
		myset.add("StumpsNeartheBowler");
		
		Iterator myIterator= myset.iterator();
		
		while(myIterator.hasNext())
		{
			System.out.println(myIterator.next());
		}
	}

}
