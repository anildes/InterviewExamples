package amrithatest;

import java.util.ArrayList;
import java.util.Collections;

public class BasicArrayList2 {
public static void main(String[] args) {
		
		// Instantiate an ArrayList Object
		// Integer is a wrapper class for 
		// the basic datatype int
		ArrayList<String> mylist = new ArrayList<String>();
		mylist.add("Anil");
		mylist.add("Ramesh");
		mylist.add("Zahim");
		mylist.add("Sunil");
		Collections.sort(mylist);
		System.out.println(mylist);
		
		
}
		

}
