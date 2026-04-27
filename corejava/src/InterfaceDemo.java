@FunctionalInterface
public interface InterfaceDemo {

    default void print() {
        System.out.println("Hello World! from Default method");
    }

    default void print2() {
        System.out.println("Hello World! from Default method 2");
    }

    static void hello() {
        System.out.println("Hello World! from Static Method");
    }

    static void hello2() {
        System.out.println("Hello World! from Static Method 2");
    }

    private void privateMethod() {
        System.out.println("Hello World! from Private Method");
    }

    private void privateMethod2() {
        System.out.println("Hello World! from Private Method 2");
    }

     void abstractMethod();
}
