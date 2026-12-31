package amrithatest;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class NavigableSetDemo {
	public static void main (String args[])
	{
		NavigableSet<Integer> myset= new TreeSet();
		myset.add(1);
		myset.add(2);
		myset.add(3);
		myset.add(4);
		myset.add(5);
		myset.add(6);
		myset.add(7);
		myset.add(8);
		myset.add(9);
		
		System.out.println("headset for 3"+myset.headSet(3,true));
		
		System.out.println("Tailset for 7"+myset.tailSet(7,false));
		
		Iterator myIterator= myset.iterator();
		
		while(myIterator.hasNext())
		{
			System.out.println(myIterator.next());
		}
	}

}
