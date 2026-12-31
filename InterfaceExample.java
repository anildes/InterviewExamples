package amrithatest;

public class InterfaceExample {

    // Define the interface
    interface Greetings {
        void sayHello();
    }

    public static void main(String[] args) {
        // Implement the interface using an anonymous inner class
        Greetings greetings = new Greetings() {
            @Override
            public void sayHello() {
                System.out.println("Hello, Anonymous Inner Class!");
            }
        };

        // Call the method
        greetings.sayHello();
    }
}

	
