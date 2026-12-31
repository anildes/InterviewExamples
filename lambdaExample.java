package amrithatest;


@FunctionalInterface
interface Greeting {
    void sayHello(String name);
}

public class lambdaExample {
    public static void main(String[] args) {
        Greeting greeting = (name) -> System.out.println("Hello, " + name);
        greeting.sayHello("Alice");
    }
}