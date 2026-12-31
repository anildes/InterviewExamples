package amrithatest;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BasicArrayList3 {
public static void main(String[] args) {
	
	int s=0;
		
	List mylist = new ArrayList();
		mylist.add("anil");
		mylist.add("Ramesh");
		mylist.add("xyz");
		 //print3rd_element(mylist);
		
		List mylist1 = new LinkedList();
		mylist1.add("Sunil");
		mylist1.add("Ramesh");
		mylist1.add("xyz");
		
		/*
		 * for(int i=0;i<=mylist.size()-1;i++) {
		 * System.out.println("Item in list is..."+mylist.get(i)); }
		 */
		
		
		//We have built in Iterator for enhanced for Loop which controls when we should be inside for loop and when we should exit for Loop.
		//Iterator is one thread and when use any api of the List that is another thread .
		  for (Object s1:mylist)
		  { 
		   System.out.println("Item in list is..."+s1);
		  mylist.remove(s1);
		  }
		 
		//print3rd_element(mylist1);
}

static void print3rd_element(List l)
{
	System.out.println(l.get(0));

}




}