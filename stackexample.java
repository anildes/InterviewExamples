package amrithatest;

import java.util.Stack;

public class stackexample {
	
	public static void main(String args[])
	{
	
	Stack mystack = new Stack();
	mystack.push("apple");
	mystack.push("orange");
	mystack.push("Mango");
	mystack.push("Kiwi");
	
	System.out.println("printing the first peeked fruit..."+mystack.peek());
	System.out.println("printing the position of the serached  fruit..."+mystack.search("orange"));
	
	System.out.println("printing the first popped out fruit..."+mystack.pop());
	System.out.println("printing the first popped out fruit..."+mystack.pop());
	System.out.println("printing the first popped out fruit..."+mystack.pop());
	System.out.println("printing the first popped out fruit..."+mystack.pop());
	System.out.println("Status of stack.."+mystack.empty());

	
	}
	
	
	
	
	

}
