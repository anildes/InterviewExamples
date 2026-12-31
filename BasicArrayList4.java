package amrithatest;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class BasicArrayList4 {
public static void main(String[] args) {
	
	int s=0;
		
	List  <String>mylist = new ArrayList();
		mylist.add("anil");
		mylist.add("Ramesh");
		mylist.add("xyz");
		mylist.add("Shyam");
		mylist.stream().filter(item -> item.startsWith("a")).forEach(i->{System.out.println("element from stream "+i);});
	
	

}




}