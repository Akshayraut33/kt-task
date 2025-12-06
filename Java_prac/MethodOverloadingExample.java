class Calculator {

    // Overloading based on number of parameters
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Overloading based on type of parameters
    double add(double a, double b) {
        return a + b;
    }

    // Overloading based on order of parameters
    String add(String a, int b) {
        return a + b;
    }

    String add(int a, String b) {
        return a + b;
    }
}

public class MethodOverloadingExample {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(10, 20));           // int, int
        System.out.println(c.add(10, 20, 30));       // int, int, int
        System.out.println(c.add(5.5, 3.2));         // double, double
        System.out.println(c.add("Count: ", 5));     // String, int
        System.out.println(c.add(100, " times"));    // int, String
    }
}
