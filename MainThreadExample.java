package amrithatest;
public class MainThreadExample {
    public static void main(String[] args) {
        // Get the current stack trace
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();

        // Extract information about the main thread
        long mainThreadId = Thread.currentThread().getId();
        String mainThreadName = Thread.currentThread().getName();

        // Display information about the main thread
        System.out.println("Main Thread ID: " + mainThreadId);
        System.out.println("Main Thread Name: " + mainThreadName);

        // Iterate through the stack trace elements
        for (StackTraceElement element : stackTrace) {
            if (element.getClassName().equals(MainThreadExample.class.getName()) && element.getMethodName().equals("main")) {
                System.out.println("Main Thread Stack Trace Element: " + element);
                break;
            }
        }
    }
}
