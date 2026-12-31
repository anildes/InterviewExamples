package amrithatest;

public class test {
	
	public static void main(String args[])
	{
			
	test t = new test();
	t.printThreadDetails(t);  
	}
	
	

	private void printThreadDetails(test test) {
		// TODO Auto-generated method stub
	System.out.println("Thread Name "+Thread.currentThread().getName());
	System.out.println("Thread Identifier "+Thread.currentThread().getId());
	System.out.println("Thread Lock status "+Thread.currentThread().holdsLock(test));
	}

}
