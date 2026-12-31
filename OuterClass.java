package amrithatest;
public class OuterClass {
	

    // Field in OuterClass
    private String message = "Hello from the Outer Class!";

    // Inner class
    public class InnerClass {
        public void displayMessage() {
            // Accessing the outer class's field
            System.out.println(message);
        }
    }

    public static void main(String[] args) {
        // Creating an instance of the outer class
        OuterClass outer = new OuterClass();

        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.displayMessage();
    }
}
