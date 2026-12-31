package amrithatest;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import java.util.Vector;

public class VectorLockStatusExample1 {
    private final Vector<Integer> vector = new Vector<>();

    public static void main(String[] args) {
        VectorLockStatusExample example = new VectorLockStatusExample();
        example.populateVector();
        example.iterateVectorAndCheckLockStatus();
    }

    private void populateVector() {
        for (int i = 1; i <= 5; i++) {
            vector.add(i);
        }
    }

    private void iterateVectorAndCheckLockStatus() {
        // Check if the current thread holds the lock before the iteration
        checkLockStatus("before operation");

        // Iterate over the vector without explicit synchronization
        for (Integer value : vector) {
            // Check if the current thread holds the lock during the operation
            performOperation(value);
            checkLockStatus("during operation");
        }

        // Check if the current thread holds the lock after the iteration
        checkLockStatus("after operation");
    }

    private void checkLockStatus(String message) {
        System.out.println("Thread holds lock " + message + ": " + Thread.holdsLock(vector));
    }

    private void performOperation(Integer value) {
        // Simulate some operation on each element
        System.out.println("Element: " + value);
    }
}
