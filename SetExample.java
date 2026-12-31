package amrithatest;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetExample {
	
	public static void main (String args[])
	{
		Set myset= new HashSet();
		myset.add("Bat");
		myset.add("StumpsneartheBatsman");
		myset.add("WicketKeeperGloves");
		myset.add("BatsMenGloves");
		myset.add("Helmets");
		myset.add("Helmets");
		myset.add("Guards");
		myset.add("CricketBag");
		myset.add("StumpsneartheBowler");
		
		Iterator myIterator= myset.iterator();
		
		while(myIterator.hasNext())
		{
			System.out.println(myIterator.next());
		}
	}

}
