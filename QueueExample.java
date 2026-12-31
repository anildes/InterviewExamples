package amrithatest;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
	public static void main (String args[])
	{
		Queue myqueue = new LinkedList();
		myqueue.add("Apple");
		myqueue.add("Orange");
		myqueue.add("Mangoe");
		System.out.println("First element.."+myqueue.element());
		myqueue.remove();
		System.out.println("Second element.."+myqueue.element());
		System.out.println("peeked element.."+myqueue.peek());
	}

}
