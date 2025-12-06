public class MethodExample {

    // User-defined method without parameters and without return type
    void greet() {
        System.out.println("Hello! Welcome to Java.");
    }

    // Method with parameters but no return type
    void displaySum(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }

    // Method with return type and parameters
    int multiply(int x, int y) {
        return x * y;
    }

    // Method overloading (same name, different parameters)
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        MethodExample obj = new MethodExample();

        obj.greet(); // Calling method
        obj.displaySum(5, 10); // Passing parameters

        int result = obj.multiply(4, 3); // Method returning a value
        System.out.println("Multiplication: " + result);

        System.out.println("Add 2 numbers: " + obj.add(10, 20));
        System.out.println("Add 3 numbers: " + obj.add(10, 20, 30));
    }
}
