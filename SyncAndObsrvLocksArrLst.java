package amrithatest;

import java.util.ArrayList;
import java.util.List;

public class SyncAndObsrvLocksArrLst {
	
	static int initialSize=5; 
	
	private static final List<Integer> myShrdList = new ArrayList<Integer>(initialSize);
	
	public static void main (String args[])

	{	
				
		for (int i=0; i<initialSize;i++)
{
	System.out.println("Lock status for Iteration count->" +i+ " before write: " + Thread.holdsLock(SyncAndObsrvLocksArrLst.class));
	writeOperation(i);
	System.out.println("Content of List..."+myShrdList.get(i));
	System.out.println("Lock status for Iteration count->" +i+ " After write: " + Thread.holdsLock(SyncAndObsrvLocksArrLst.class));
}
		
			
	}
	
		
	public synchronized static void writeOperation(int j)
	{
		try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
		System.out.println("Lock status for Iteration count->" +j+ " Inside write method: " + Thread.holdsLock(SyncAndObsrvLocksArrLst.class));
		myShrdList.add(j);
		
		
	}

}
