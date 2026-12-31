package amrithatest;

import java.util.ArrayList;

public class SynchronizedArrayListExample {
    private static final ArrayList<Integer> sharedList = new ArrayList<>();

    public static void main(String[] args) {
       
        // Perform write operations
        for (int i = 0; i < 5; i++) {
        	// Check if the current thread holds the lock before write operations
            System.out.println("Lock status for Iteration count->" +i+ " before write: " + Thread.holdsLock(SynchronizedArrayListExample.class));
            writeOperation(i);
            System.out.println("After Write operation for the Iteration count->"+i+" completed - Lock status.. "+Thread.holdsLock(SynchronizedArrayListExample.class)+" when released by thread: " + Thread.currentThread().getName());
        }
    
    
    }

    // Synchronized method for write operation
    private synchronized static void writeOperation(int value) {
        System.out.println("Writing value: " + value + " - Lock status.." +Thread.holdsLock(SynchronizedArrayListExample.class)+ ".. when acquired by thread: " + Thread.currentThread().getName());

        // Simulate some processing
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        //This is list operation of adding value 

        sharedList.add(value);
       
    }

    // Synchronized method for read operation
  
}
