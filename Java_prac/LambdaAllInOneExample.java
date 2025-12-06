// Functional Interface 1 (no parameters)
interface Greeting {
    void sayHello();
}

// Functional Interface 2 (with parameters)
interface Calculator {
    int add(int a, int b);
}

public class LambdaAllInOneExample {
    public static void main(String[] args) {

        // -----------------------------------------
        // 1️⃣ OLD WAY (Anonymous Inner Class)
        // -----------------------------------------
        Greeting oldWay = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello from OLD way!");
            }
        };
        oldWay.sayHello();


        // -----------------------------------------
        // 2️⃣ LAMBDA (No Parameters)
        // -----------------------------------------
        Greeting lambdaGreeting = () -> System.out.println("Hello from LAMBDA!");
        lambdaGreeting.sayHello();


        // -----------------------------------------
        // 3️⃣ LAMBDA (With Parameters)
        // -----------------------------------------
        Calculator calc = (a, b) -> a + b;
        System.out.println("Addition using Lambda: " + calc.add(10, 20));
    }
}
