package amrithatest;

import java.util.LinkedList;

public class LinkedListExample {
	
	public static void main(String args[]) {
		LinkedList list = new LinkedList();

		list.add("Rama");
		list.add("Seeta");
		list.add("Lakshamana");
		list.add("Hanumana");

		System.out.println(list);

		list.remove(2);

		System.out.println(list);

	}
	
	
	
	
	

}
