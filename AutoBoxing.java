package amrithatest;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class AutoBoxing {
public static void main(String[] args) {
	//int i=30;
	
	Integer s=10;
	
	
	Integer s1=Integer.valueOf(20);
		
	
	List<Integer> mylist = new ArrayList<Integer>();
	mylist.add(1);
	mylist.add(2);
	mylist.add(3);
	mylist.add(4);
	mylist.stream().forEach(i -> {
		System.out.println("element from stream " + i);
	});
	  
	 
	//System.out.println("i is "+i);
	System.out.println("s is "+s);
	System.out.println("s1 is "+s1);
}




}