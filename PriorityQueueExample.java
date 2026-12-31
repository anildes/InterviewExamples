package amrithatest;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueExample {
	public static void main (String args[])
	{
		Queue myqueue = new PriorityQueue(Collections.reverseOrder());
		myqueue.add("Apple");
		myqueue.add("Orange");
		myqueue.add("Mangoe");
		System.out.println("First element.."+myqueue.poll());
		System.out.println("Second element.."+myqueue.poll());
		System.out.println("Third element..."+myqueue.poll());
		
		

}
}
