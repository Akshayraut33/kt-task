public class OperatorExample {

    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Relational Operators
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));

        // Logical Operators
        boolean x = true;
        boolean y = false;
        System.out.println("x && y: " + (x && y));
        System.out.println("x || y: " + (x || y));
        System.out.println("!x: " + (!x));

        // Assignment Operators
        int num = 20;
        num += 5; // num = num + 5
        System.out.println("num after += : " + num);

        // Unary Operators
        int p = 10;
        System.out.println("p++: " + p++); // Post-increment
        System.out.println("++p: " + ++p); // Pre-increment

        // Ternary Operator
        String result = (a > b) ? "a is greater" : "b is greater";
        System.out.println(result);
    }
}
