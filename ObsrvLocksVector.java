package amrithatest;

import java.util.Vector;

public class ObsrvLocksVector extends Vector{
	
	
	
	
	static int initialSize=5; 
	
	private static final Vector<Integer> myVector = new Vector<Integer>(initialSize);

	
	public static void main (String args[])

	{	
				
		for (int i=0; i<initialSize;i++)
{
	System.out.println("Lock status for Iteration count->" +i+ " before write: " + Thread.holdsLock(ObsrvLocksVector.class));
	writeOperation(i);
	System.out.println("Content of List..."+myVector.get(i));
	System.out.println("Lock status for Iteration count->" +i+ " After write: " + Thread.holdsLock(ObsrvLocksVector.class));
}
		
			
	}
	
	
	@Override public  boolean add(Object E)
	
	{
		System.out.println("Inside override");
		return true;
		
	}
	
		
	public  static void writeOperation(int j)
	{
		try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
		System.out.println("Lock status for Iteration count->" +j+ " Inside write method: " + Thread.holdsLock(ObsrvLocksVector.class));
		myVector.add(j);
		
		
	}
	
	
	
	

}
